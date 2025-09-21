# Diretório de fontes
SRC_DIR := src

# Diretório para classes compiladas
BIN_DIR := bin

# Todos os arquivos Java
JAVA_FILES := $(shell find $(SRC_DIR) -name "*.java")

# Classe principal (com pacote correto)
MAIN_CLASS := app.Main

.PHONY: all compile run clean

# Alvo principal
all: compile run

# Compila todos os arquivos Java
compile:
	@echo "Compilando arquivos Java..."
	@mkdir -p $(BIN_DIR)
	javac -d $(BIN_DIR) $(JAVA_FILES)
	@echo "Compilação concluída."

# Executa o programa
run:
	@echo "Executando programa..."
	java -cp $(BIN_DIR) $(MAIN_CLASS)

# Limpa os arquivos .class
clean:
	@echo "Limpando arquivos .class..."
	@if [ -d "$(BIN_DIR)" ]; then find $(BIN_DIR) -name "*.class" -type f -delete; fi
	@echo "Limpeza concluída."
