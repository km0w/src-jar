/*
 * Decompiled with CFR 0.152.
 */
package net.optifine.expr;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.src.Config;
import net.optifine.expr.ConstantFloat;
import net.optifine.expr.ExpressionType;
import net.optifine.expr.FunctionBool;
import net.optifine.expr.FunctionFloat;
import net.optifine.expr.FunctionFloatArray;
import net.optifine.expr.FunctionType;
import net.optifine.expr.IExpression;
import net.optifine.expr.IExpressionBool;
import net.optifine.expr.IExpressionFloat;
import net.optifine.expr.IExpressionResolver;
import net.optifine.expr.ParseException;
import net.optifine.expr.Token;
import net.optifine.expr.TokenParser;
import net.optifine.expr.TokenType;

public class ExpressionParser {
    private IExpressionResolver expressionResolver;

    public ExpressionParser(IExpressionResolver expressionResolver) {
        this.expressionResolver = expressionResolver;
    }

    public IExpressionFloat parseFloat(String str) throws ParseException {
        IExpression iexpression = this.parse(str);
        if (!(iexpression instanceof IExpressionFloat)) {
            throw new ParseException("Not a float expression: " + String.valueOf((Object)iexpression.getExpressionType()));
        }
        return (IExpressionFloat)iexpression;
    }

    public IExpressionBool parseBool(String str) throws ParseException {
        IExpression iexpression = this.parse(str);
        if (!(iexpression instanceof IExpressionBool)) {
            throw new ParseException("Not a boolean expression: " + String.valueOf((Object)iexpression.getExpressionType()));
        }
        return (IExpressionBool)iexpression;
    }

    public IExpression parse(String str) throws ParseException {
        try {
            Token[] atoken = TokenParser.parse(str);
            if (atoken == null) {
                return null;
            }
            ArrayDeque<Token> deque = new ArrayDeque<Token>(Arrays.asList(atoken));
            return this.parseInfix(deque);
        }
        catch (IOException ioexception) {
            throw new ParseException(ioexception.getMessage(), ioexception);
        }
    }

    private IExpression parseInfix(Deque<Token> deque) throws ParseException {
        if (deque.isEmpty()) {
            return null;
        }
        LinkedList<IExpression> list = new LinkedList<IExpression>();
        LinkedList<Token> list1 = new LinkedList<Token>();
        IExpression iexpression = this.parseExpression(deque);
        ExpressionParser.checkNull(iexpression, "Missing expression");
        list.add(iexpression);
        Token token2;
        while ((token2 = deque.poll()) != null) {
            if (token2.getType() != TokenType.OPERATOR) {
                throw new ParseException("Invalid operator: " + String.valueOf(token2));
            }
            IExpression iexpression1 = this.parseExpression(deque);
            ExpressionParser.checkNull(iexpression1, "Missing expression");
            list1.add(token2);
            list.add(iexpression1);
        }
        return this.makeInfix(list, list1);
    }

    private IExpression makeInfix(List<IExpression> listExpr, List<Token> listOper) throws ParseException {
        LinkedList<FunctionType> list = new LinkedList<FunctionType>();
        for (Token token2 : listOper) {
            FunctionType functiontype = FunctionType.parse(token2.getText());
            ExpressionParser.checkNull((Object)functiontype, "Invalid operator: " + String.valueOf(token2));
            list.add(functiontype);
        }
        return this.makeInfixFunc(listExpr, list);
    }

    private IExpression makeInfixFunc(List<IExpression> listExpr, List<FunctionType> listFunc) throws ParseException {
        if (listExpr.size() != listFunc.size() + 1) {
            throw new ParseException("Invalid infix expression, expressions: " + listExpr.size() + ", operators: " + listFunc.size());
        }
        if (listExpr.size() == 1) {
            return listExpr.get(0);
        }
        int i2 = Integer.MAX_VALUE;
        int j = Integer.MIN_VALUE;
        for (FunctionType functiontype : listFunc) {
            i2 = Math.min(functiontype.getPrecedence(), i2);
            j = Math.max(functiontype.getPrecedence(), j);
        }
        if (j >= i2 && j - i2 <= 10) {
            for (int k = j; k >= i2; --k) {
                this.mergeOperators(listExpr, listFunc, k);
            }
            if (listExpr.size() == 1 && listFunc.size() == 0) {
                return listExpr.get(0);
            }
            throw new ParseException("Error merging operators, expressions: " + listExpr.size() + ", operators: " + listFunc.size());
        }
        throw new ParseException("Invalid infix precedence, min: " + i2 + ", max: " + j);
    }

    private void mergeOperators(List<IExpression> listExpr, List<FunctionType> listFuncs, int precedence) throws ParseException {
        for (int i2 = 0; i2 < listFuncs.size(); ++i2) {
            FunctionType functiontype = listFuncs.get(i2);
            if (functiontype.getPrecedence() != precedence) continue;
            listFuncs.remove(i2);
            IExpression iexpression = listExpr.remove(i2);
            IExpression iexpression1 = listExpr.remove(i2);
            IExpression iexpression2 = ExpressionParser.makeFunction(functiontype, new IExpression[]{iexpression, iexpression1});
            listExpr.add(i2, iexpression2);
            --i2;
        }
    }

    private IExpression parseExpression(Deque<Token> deque) throws ParseException {
        Token token2 = deque.poll();
        ExpressionParser.checkNull(token2, "Missing expression");
        switch (token2.getType()) {
            case NUMBER: {
                return ExpressionParser.makeConstantFloat(token2);
            }
            case IDENTIFIER: {
                FunctionType functiontype = this.getFunctionType(token2, deque);
                if (functiontype != null) {
                    return this.makeFunction(functiontype, deque);
                }
                return this.makeVariable(token2);
            }
            case BRACKET_OPEN: {
                return this.makeBracketed(token2, deque);
            }
            case OPERATOR: {
                FunctionType functiontype1 = FunctionType.parse(token2.getText());
                ExpressionParser.checkNull((Object)functiontype1, "Invalid operator: " + String.valueOf(token2));
                if (functiontype1 == FunctionType.PLUS) {
                    return this.parseExpression(deque);
                }
                if (functiontype1 == FunctionType.MINUS) {
                    IExpression iexpression1 = this.parseExpression(deque);
                    return ExpressionParser.makeFunction(FunctionType.NEG, new IExpression[]{iexpression1});
                }
                if (functiontype1 != FunctionType.NOT) break;
                IExpression iexpression = this.parseExpression(deque);
                return ExpressionParser.makeFunction(FunctionType.NOT, new IExpression[]{iexpression});
            }
        }
        throw new ParseException("Invalid expression: " + String.valueOf(token2));
    }

    private static IExpression makeConstantFloat(Token token2) throws ParseException {
        float f = Config.parseFloat(token2.getText(), Float.NaN);
        if (f == Float.NaN) {
            throw new ParseException("Invalid float value: " + String.valueOf(token2));
        }
        return new ConstantFloat(f);
    }

    private FunctionType getFunctionType(Token token2, Deque<Token> deque) throws ParseException {
        Token token1 = deque.peek();
        if (token1 != null && token1.getType() == TokenType.BRACKET_OPEN) {
            FunctionType enumfunctiontype1 = FunctionType.parse(token1.getText());
            ExpressionParser.checkNull((Object)enumfunctiontype1, "Unknown function: " + String.valueOf(token1));
            return enumfunctiontype1;
        }
        FunctionType functiontype = FunctionType.parse(token2.getText());
        if (functiontype == null) {
            return null;
        }
        if (functiontype.getParameterCount(new IExpression[0]) > 0) {
            throw new ParseException("Missing arguments: " + String.valueOf((Object)functiontype));
        }
        return functiontype;
    }

    private IExpression makeFunction(FunctionType type, Deque<Token> deque) throws ParseException {
        Token token2;
        if (type.getParameterCount(new IExpression[0]) == 0 && ((token2 = deque.peek()) == null || token2.getType() != TokenType.BRACKET_OPEN)) {
            return ExpressionParser.makeFunction(type, new IExpression[0]);
        }
        Token token1 = deque.poll();
        Deque<Token> deque2 = ExpressionParser.getGroup(deque, TokenType.BRACKET_CLOSE, true);
        IExpression[] aiexpression = this.parseExpressions(deque2);
        return ExpressionParser.makeFunction(type, aiexpression);
    }

    private IExpression[] parseExpressions(Deque<Token> deque) throws ParseException {
        ArrayList<IExpression> list = new ArrayList<IExpression>();
        while (true) {
            Deque<Token> deque2;
            IExpression iexpression;
            if ((iexpression = this.parseInfix(deque2 = ExpressionParser.getGroup(deque, TokenType.COMMA, false))) == null) {
                IExpression[] aiexpression = list.toArray(new IExpression[list.size()]);
                return aiexpression;
            }
            list.add(iexpression);
        }
    }

    private static IExpression makeFunction(FunctionType type, IExpression[] args2) throws ParseException {
        ExpressionType[] aexpressiontype = type.getParameterTypes(args2);
        if (args2.length != aexpressiontype.length) {
            throw new ParseException("Invalid number of arguments, function: \"" + type.getName() + "\", count arguments: " + args2.length + ", should be: " + aexpressiontype.length);
        }
        for (int i2 = 0; i2 < args2.length; ++i2) {
            ExpressionType expressiontype1;
            IExpression iexpression = args2[i2];
            ExpressionType expressiontype = iexpression.getExpressionType();
            if (expressiontype == (expressiontype1 = aexpressiontype[i2])) continue;
            throw new ParseException("Invalid argument type, function: \"" + type.getName() + "\", index: " + i2 + ", type: " + String.valueOf((Object)expressiontype) + ", should be: " + String.valueOf((Object)expressiontype1));
        }
        if (type.getExpressionType() == ExpressionType.FLOAT) {
            return new FunctionFloat(type, args2);
        }
        if (type.getExpressionType() == ExpressionType.BOOL) {
            return new FunctionBool(type, args2);
        }
        if (type.getExpressionType() == ExpressionType.FLOAT_ARRAY) {
            return new FunctionFloatArray(type, args2);
        }
        throw new ParseException("Unknown function type: " + String.valueOf((Object)type.getExpressionType()) + ", function: " + type.getName());
    }

    private IExpression makeVariable(Token token2) throws ParseException {
        if (this.expressionResolver == null) {
            throw new ParseException("Model variable not found: " + String.valueOf(token2));
        }
        IExpression iexpression = this.expressionResolver.getExpression(token2.getText());
        if (iexpression == null) {
            throw new ParseException("Model variable not found: " + String.valueOf(token2));
        }
        return iexpression;
    }

    private IExpression makeBracketed(Token token2, Deque<Token> deque) throws ParseException {
        Deque<Token> deque2 = ExpressionParser.getGroup(deque, TokenType.BRACKET_CLOSE, true);
        return this.parseInfix(deque2);
    }

    private static Deque<Token> getGroup(Deque<Token> deque, TokenType tokenTypeEnd, boolean tokenEndRequired) throws ParseException {
        ArrayDeque<Token> deque3 = new ArrayDeque<Token>();
        int i2 = 0;
        Iterator<Token> iterator2 = deque.iterator();
        while (iterator2.hasNext()) {
            Token token2 = iterator2.next();
            iterator2.remove();
            if (i2 == 0 && token2.getType() == tokenTypeEnd) {
                return deque3;
            }
            deque3.add(token2);
            if (token2.getType() == TokenType.BRACKET_OPEN) {
                ++i2;
            }
            if (token2.getType() != TokenType.BRACKET_CLOSE) continue;
            --i2;
        }
        if (tokenEndRequired) {
            throw new ParseException("Missing end token: " + String.valueOf((Object)tokenTypeEnd));
        }
        return deque3;
    }

    private static void checkNull(Object obj, String message) throws ParseException {
        if (obj == null) {
            throw new ParseException(message);
        }
    }
}

