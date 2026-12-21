# Compiler and runtime settings
JAVAC = javac
JAVA = java
SRC_DIR = src
BIN_DIR = bin

MAIN_CLASS = com.diegoagtz.lox.Lox
GENERATE_AST = com.diegoagtz.tool.GenerateAst


# Find all .java files inside SRC_DIR
SOURCES := $(shell find $(SRC_DIR) -name "*.java")

# Default target: compile and run
all: compile run

# Compile all Java files into the bin directory
compile:
	@mkdir -p $(BIN_DIR)
	$(JAVAC) -d $(BIN_DIR) -sourcepath $(SRC_DIR) $(SOURCES)

# Run the program using the bin directory as the classpath
run: compile
	$(JAVA) -cp $(BIN_DIR) $(MAIN_CLASS)

# Remove all compiled files
clean:
	rm -rf $(BIN_DIR)

generate-ast: compile
	$(JAVA) -cp $(BIN_DIR) $(GENERATE_AST) ./src/main/java/com/diegoagtz/lox

.PHONY: all compile run clean
