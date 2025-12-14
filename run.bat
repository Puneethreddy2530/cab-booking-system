@echo off
REM Compile all Java files
echo Compiling Java files...
javac backend/*.java frontend/*.java

REM Run the application
echo Starting Cab Booking System...
java -cp . frontend.CabBookingApp

pause
