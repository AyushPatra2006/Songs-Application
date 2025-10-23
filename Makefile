runApplication:
	javac App.java
	java App
runAllTests:
	javac -cp .:../junit5.jar FrontendTests.java
	java -jar ../junit5.jar -cp . -c FrontendTests
clean:
	find . -name "*.class" -delete
