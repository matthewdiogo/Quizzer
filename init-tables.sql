-- create
CREATE database quizgame;
-- drop
DROP DATABASE quizgame;


DROP TABLE IF EXISTS answers,
                      options,
                      quiz_questions,
                      scores,
                      questions,
                      quizzes,
                      users
CASCADE;

-- testing
SELECT user_id, username, password, salt, is_admin
FROM users
WHERE username = 'xx'
AND ENCODE(SHA256(('xx' || salt)::bytea), 'hex') = password;

select ENCODE(SHA256(('xx' || salt)::bytea), 'hex') from users where username = 'xx'


select * from users;

CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    salt UUID NOT NULL,
    is_admin BOOLEAN DEFAULT FALSE
);

-- Quizzes Table
CREATE TABLE quizzes (
    quiz_id SERIAL PRIMARY KEY,
    title VARCHAR(50) NOT NULL,
    created_by INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE -- easier delete
);

-- Questions Table
CREATE TABLE questions (
    question_id SERIAL PRIMARY KEY,
    question_text TEXT NOT NULL,
    question_type VARCHAR(20) CHECK (question_type IN ('multiple', 'short answer')), -- will use java to settle options 1,2,3
	created_by INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE
);

-- Scores Table (user attempts + leaderboard data)
CREATE TABLE scores (
    score_id SERIAL PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
    quiz_id INT NOT NULL REFERENCES quizzes(quiz_id) ON DELETE CASCADE,
    points INT NOT NULL,
	time_taken NUMERIC(8,2) NOT NULL -- seconds + 2 after decimal, the 8 here is custom
);

-- Options Table (can have true/false, short answer, multiple choice)
CREATE TABLE options (
    option_id SERIAL PRIMARY KEY,
    question_id INT NOT NULL REFERENCES questions(question_id) ON DELETE CASCADE,
    option_text TEXT NOT NULL,
    is_correct BOOLEAN DEFAULT FALSE
);

-- Answers Table (records what users answered)
CREATE TABLE answers (
    answer_id SERIAL PRIMARY KEY,
    question_id INT NOT NULL REFERENCES questions(question_id) ON DELETE CASCADE,
    option_id INT REFERENCES options(option_id) ON DELETE SET NULL,
    answer_text TEXT
);

-- Quiz to Questions Table (bridge for many-to-many quiz-question)
CREATE TABLE quiz_questions (
    quiz_question_id SERIAL PRIMARY KEY,
    quiz_id INT NOT NULL REFERENCES quizzes(quiz_id) ON DELETE CASCADE,
    question_id INT NOT NULL REFERENCES questions(question_id) ON DELETE CASCADE,
	UNIQUE (quiz_id, question_id)
);