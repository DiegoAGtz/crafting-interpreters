package com.diegoagtz.lox;

/**
 * We note only which line the token appears on, but more
 * sophisticated implementations include the column and lenght
 * too.
 */
class Token {
    final TokenType type;
    final String lexeme;
    final Object literal;
    final int line;

    Token(TokenType type, String lexeme, Object literal, int line) {
        this.type    = type;
        this.lexeme  = lexeme;
        this.literal = literal;
        this.line    = line;
    }

    public String toString() {
        return type + " " + lexeme + " " + literal;
    }
}
