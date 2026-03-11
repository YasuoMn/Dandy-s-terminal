JAVAC = javac
JAVA = java
MAIN_CLASS = dandyterminal.DandyTerminal
INPUT_FILE = toons.txt

all: compile run

compile:
	$(JAVAC) -d . dandyterminal/*.java

run: compile
	$(JAVA) $(MAIN_CLASS) $(INPUT_FILE)

clean:
	# Remove only compiled Java class files, keep source .java files and directories
	rm -f dandyterminal/*.class

.PHONY: all compile run clean