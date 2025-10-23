runApplication:
	javac -cp . App.java
	java App
runAllTests:
	javac -cp .:../junit5.jar FrontendTests.java
	java -jar ../junit5.jar FrontendTests
clean:
	find . -name "*.class" -delete
