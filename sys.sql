--sys.sql
--This is a comment line
--Author Swarnamayee
--The (--) represents the comment line
--How to start Oracle database?
Run SQL Command Line ->Open this application

--How to connect with the System user in Oracle?
sql>conn sys as sysdba;
Then it will prompt for the password:
Enter your password : example -> <system>

--How to check current user
sql>sho user;
It will show the current user where we have logged in.

The SYS user is the admin of our Oracle database

From the admin we can change or set or create new users.
To create user we must login to system.

--How to create a user in Oracle?
In Oracle unlike other database we have a single database structure i.e. orcl.

To operate with multiple accounts we have to create users.
Through the users we have perform all the operations.