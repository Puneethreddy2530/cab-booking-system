@echo off
echo ====================================
echo  Cab Booking System - GitHub Setup
echo ====================================
echo.

REM Navigate to the project directory
cd /d "c:\Users\punee\Desktop\All_Projects\cab bookingg\cab bookingg"

echo Step 1: Initializing Git repository...
git init

echo.
echo Step 2: Adding all files...
git add .

echo.
echo Step 3: Creating initial commit...
git commit -m "Initial commit: Cab Booking System with Java Swing GUI"

echo.
echo Step 4: Renaming branch to main...
git branch -M main

echo.
echo Step 5: Adding remote repository...
echo Please create a new repository at: https://github.com/Puneethreddy2530/cab-booking-system
echo Press any key after creating the repository on GitHub...
pause > nul

git remote add origin https://github.com/Puneethreddy2530/cab-booking-system.git

echo.
echo Step 6: Pushing to GitHub...
git push -u origin main

echo.
echo ====================================
echo  Setup Complete!
echo ====================================
echo Your code has been pushed to:
echo https://github.com/Puneethreddy2530/cab-booking-system
echo.
pause
