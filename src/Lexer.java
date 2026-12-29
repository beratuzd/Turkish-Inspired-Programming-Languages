import java.util.ArrayList;
import java.util.List;

/**
 * Kaynak kodu karakter karakter okuyup Token listesine çevirir.
 *
 * Sebesta, Concepts of Programming Languages (10. baskı, Bölüm 4) içindeki lex()
 * akışını temel alır: boşlukları atla, ilk karakterin sınıfına bak, lexeme'i topla,
 * token'ı üret. Anahtar sözcükler SymbolTable üzerinden ayırt edilir.
 */
public class Lexer {

    public static class LexerException extends RuntimeException {
        public LexerException(String message) {
            super(message);
        }
    }

    private static final char END = '\0';
    private static final String TURKISH_LETTERS = "çğışüöÇĞİŞÜÖ";

    private final String source;
    private final SymbolTable symbolTable;
    private final List<Token> tokens = new ArrayList<>();

    private int position = 0;
    private int line = 1;

    public Lexer(String source, SymbolTable symbolTable) {
        this.source = source;
        this.symbolTable = symbolTable;
    }

    // ─── Ana Akış / Main Flow ─────────────────────────────────────────────────

    public List<Token> tokenize() {
        skipWhitespaceAndComments();
        while (!isAtEnd()) {
            lex();
            skipWhitespaceAndComments();
        }
        addToken(TokenType.EOF, "EOF");
        return tokens;
    }

    /** Sebesta'daki lex(): sıradaki karakterin sınıfına göre tek bir token üretir. */
    private void lex() {
        char c = peek();
        if (isLetter(c)) {
            readWord();
        } else if (isDigit(c)) {
            readNumber();
        } else {
            readSymbol();
        }
    }

    // ─── Boşluklar ve Yorumlar / Whitespace and Comments ──────────────────────

    private void skipWhitespaceAndComments() {
        while (!isAtEnd()) {
            char c = peek();
            if (Character.isWhitespace(c) || c == '\uFEFF') { // \uFEFF: Not Defteri'nin eklediği BOM
                advance();
            } else if (c == '/' && peekNext() == '/') {
                while (!isAtEnd() && peek() != '\n') {
                    advance();
                }
            } else if (c == '/' && peekNext() == '*') {
                skipBlockComment();
            } else {
                return;
            }
        }
    }

    private void skipBlockComment() {
        int startLine = line;
        advance(); // '/'
        advance(); // '*'
        while (!(peek() == '*' && peekNext() == '/')) {
            if (isAtEnd()) {
                throw new LexerException(
                    String.format("Satir %d: Yorum kapatilmadi, '*/' bekleniyordu.", startLine));
            }
            advance();
        }
        advance(); // '*'
        advance(); // '/'
    }

    // ─── Sözcükler ve Sayılar / Words and Numbers ─────────────────────────────

    private void readWord() {
        int start = position;
        while (isLetter(peek()) || isDigit(peek()) || peek() == '_') {
            advance();
        }
        String word = source.substring(start, position);

        if (symbolTable.isKeyword(word)) {
            addToken(symbolTable.lookup(word), word);
        } else {
            symbolTable.install(word);
            addToken(TokenType.IDENTIFIER, word);
        }
    }

    private void readNumber() {
        int start = position;
        while (isDigit(peek())) {
            advance();
        }
        addToken(TokenType.INT_LITERAL, source.substring(start, position));
    }

    // ─── Operatörler ve Ayraçlar / Operators and Separators ───────────────────

    private void readSymbol() {
        char c = advance();
        switch (c) {
            case '(': addToken(TokenType.LPAREN, "(");    break;
            case ')': addToken(TokenType.RPAREN, ")");    break;
            case '{': addToken(TokenType.LBRACE, "{");    break;
            case '}': addToken(TokenType.RBRACE, "}");    break;
            case ';': addToken(TokenType.SEMICOLON, ";"); break;
            case ',': addToken(TokenType.COMMA, ",");     break;
            case '*': addToken(TokenType.MULT, "*");      break;
            case '/': addToken(TokenType.DIV, "/");       break;

            case '+': oneOrTwo('+', TokenType.INCREMENT, "+", TokenType.PLUS);   break;
            case '-': oneOrTwo('-', TokenType.DECREMENT, "-", TokenType.MINUS);  break;
            case '=': oneOrTwo('=', TokenType.EQ,        "=", TokenType.ASSIGN); break;
            case '<': oneOrTwo('=', TokenType.LTE,       "<", TokenType.LT);     break;
            case '>': oneOrTwo('=', TokenType.GTE,       ">", TokenType.GT);     break;

            case '!':
                if (peek() != '=') {
                    throw new LexerException(
                        String.format("Satir %d: '!' tek basina kullanilamaz, '!=' bekleniyordu.", line));
                }
                advance();
                addToken(TokenType.NEQ, "!=");
                break;

            default:
                System.out.printf("[SÖZCÜKSEL HATA] Satir %d: Tanimsiz karakter '%c' (Unicode: U+%04X)%n",
                                  line, c, (int) c);
                addToken(TokenType.UNKNOWN, String.valueOf(c));
        }
    }

    /** Sıradaki karakter second ise iki karakterli, değilse tek karakterli token ekler. */
    private void oneOrTwo(char second, TokenType twoCharType, String first, TokenType oneCharType) {
        if (peek() == second) {
            advance();
            addToken(twoCharType, first + second);
        } else {
            addToken(oneCharType, first);
        }
    }

    // ─── Yardımcılar / Helpers ────────────────────────────────────────────────

    private void addToken(TokenType type, String value) {
        tokens.add(new Token(type, value, line));
    }

    private boolean isAtEnd() {
        return position >= source.length();
    }

    private char peek() {
        return isAtEnd() ? END : source.charAt(position);
    }

    private char peekNext() {
        return position + 1 < source.length() ? source.charAt(position + 1) : END;
    }

    private char advance() {
        char c = source.charAt(position++);
        if (c == '\n') {
            line++;
        }
        return c;
    }

    private boolean isLetter(char c) {
        return Character.isLetter(c) || TURKISH_LETTERS.indexOf(c) >= 0;
    }

    private boolean isDigit(char c) {
        return c >= '0' && c <= '9';
    }
}
