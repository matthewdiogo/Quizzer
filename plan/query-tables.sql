
-- User Management
    -- Validate that a username and password are correct.
	select * from users where username = 'correct' and password = 'correct';
	
    -- Add a new user account.
	insert into users (username, password)
	values ('Ricky', 'morty455');
	
    -- List all the accounts.
	select * from users;
	
    -- Search for accounts by username.
	select * from users
	where username = 'Rick';

-- Quiz
    -- List all quizzes.
	select * from quizzes;
	
    -- List all quizzes created by a user.
	select quiz_id, title
	from quizzes
	where created_by = 1; -- this being id
	
    -- List all questions available.
	select * from questions;
	
    -- List all questions for a quiz.
	select * from questions q
	join quiz_questions qq on q.question_id = qq.question_id
	where qq.quiz_id = 1;
	
    -- List the top 5 players for a quiz.
	select u.username, s.points, s.time_taken, s.attempt_date
	from scores s
	join users u on s.user_id = u.user_id
	where s.quiz_id = 1
	order by s.points desc, s.time_taken asc
	limit 5;
	
    -- Create a new quiz.
	insert into quizzes (title, created_by)
	values ('Quiz 1!', 1);
	
    -- Create a new question.
	insert into questions (question_text, question_type)
	values ('What is 1+1?', 'short answer');
	
    -- Add a question to a quiz.
	insert into quiz_questions (quiz_id, question_id)
	values (1,2); -- just noticed i need a pk for this table cause i cant add 1&1 or 2&2 etc lol, ill change it later
	
    -- Remove a question from a quiz.
	delete from quiz_questions
	where quiz_id = 1 and question_id = 2;

-- Playing
    -- List all quizzes a player is allowed to play.
	select quiz_id, title from quizzes;
	
    -- Add the score for a player's quiz attempt, and the time taken to complete.
	insert into scores (user_id, quiz_id, points, time_taken)
	values (1, 1, 69, 69);

	