
-- Users Table
CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    is_admin BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Quizzes Table
CREATE TABLE quizzes (
    quiz_id SERIAL PRIMARY KEY,
    title VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE -- easier delete
);

-- Questions Table
CREATE TABLE questions (
    question_id SERIAL PRIMARY KEY,
    question_text TEXT NOT NULL,
    question_type VARCHAR(20) CHECK (question_type IN ('multiple', 'true/false', 'short answer')), -- will use java to settle options 1,2,3
	created_by INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE
);

-- Scores Table (user attempts + leaderboard data)
CREATE TABLE scores (
    score_id SERIAL PRIMARY KEY,
    user_id INT NOT NULL REFERENCES users(user_id) ON DELETE CASCADE,
    quiz_id INT NOT NULL REFERENCES quizzes(quiz_id) ON DELETE CASCADE,
    points INT,
    time_taken INT,
    attempt_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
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
    option_id INT REFERENCES options(option_id) ON DELETE CASCADE,
    answer_text TEXT
);

-- Quiz to Ques Table (bridge for many-to-many quiz-question)
CREATE TABLE quiz_questions (
    quiz_question_id SERIAL PRIMARY KEY,
    quiz_id INT NOT NULL REFERENCES quizzes(quiz_id) ON DELETE CASCADE,
    question_id INT NOT NULL REFERENCES questions(question_id) ON DELETE CASCADE
);