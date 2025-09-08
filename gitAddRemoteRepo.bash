#Navigate to your project directory:

cd path\to\your\loginapp

#Initialize a Git repository:

git init

#Add all project files to staging:

git add .

#Commit the staged files:

git commit -m "Initial commit"

#Create a .gitignore file (optional but recommended):

echo target/ > .gitignore
echo .idea/ >> .gitignore
echo *.iml >> .gitignore

#Add and commit the .gitignore file:

git add .gitignore
git commit -m "Add .gitignore file"

#Connect to the remote repository:

git remote add origin https://github.com/username/repository-name.git

#Push your code to the remote repository:

git push -u origin master
