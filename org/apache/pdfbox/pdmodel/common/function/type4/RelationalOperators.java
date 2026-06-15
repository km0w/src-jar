/*
 * Decompiled with CFR 0.152.
 */
package org.apache.pdfbox.pdmodel.common.function.type4;

import java.util.Stack;
import org.apache.pdfbox.pdmodel.common.function.type4.ExecutionContext;
import org.apache.pdfbox.pdmodel.common.function.type4.Operator;

class RelationalOperators {
    private RelationalOperators() {
    }

    static class Ne
    extends Eq {
        Ne() {
        }

        @Override
        protected boolean isEqual(Object op1, Object op2) {
            boolean result2 = super.isEqual(op1, op2);
            return !result2;
        }
    }

    static class Lt
    extends AbstractNumberComparisonOperator {
        Lt() {
        }

        @Override
        protected boolean compare(Number num1, Number num2) {
            return num1.floatValue() < num2.floatValue();
        }
    }

    static class Le
    extends AbstractNumberComparisonOperator {
        Le() {
        }

        @Override
        protected boolean compare(Number num1, Number num2) {
            return num1.floatValue() <= num2.floatValue();
        }
    }

    static class Gt
    extends AbstractNumberComparisonOperator {
        Gt() {
        }

        @Override
        protected boolean compare(Number num1, Number num2) {
            return num1.floatValue() > num2.floatValue();
        }
    }

    static class Ge
    extends AbstractNumberComparisonOperator {
        Ge() {
        }

        @Override
        protected boolean compare(Number num1, Number num2) {
            return num1.floatValue() >= num2.floatValue();
        }
    }

    private static abstract class AbstractNumberComparisonOperator
    implements Operator {
        private AbstractNumberComparisonOperator() {
        }

        @Override
        public void execute(ExecutionContext context) {
            Stack<Object> stack = context.getStack();
            Object op2 = stack.pop();
            Object op1 = stack.pop();
            Number num1 = (Number)op1;
            Number num2 = (Number)op2;
            boolean result2 = this.compare(num1, num2);
            stack.push(result2);
        }

        protected abstract boolean compare(Number var1, Number var2);
    }

    static class Eq
    implements Operator {
        Eq() {
        }

        @Override
        public void execute(ExecutionContext context) {
            Stack<Object> stack = context.getStack();
            Object op2 = stack.pop();
            Object op1 = stack.pop();
            boolean result2 = this.isEqual(op1, op2);
            stack.push(result2);
        }

        protected boolean isEqual(Object op1, Object op2) {
            boolean result2;
            if (op1 instanceof Number && op2 instanceof Number) {
                Number num1 = (Number)op1;
                Number num2 = (Number)op2;
                result2 = Float.compare(num1.floatValue(), num2.floatValue()) == 0;
            } else {
                result2 = op1.equals(op2);
            }
            return result2;
        }
    }
}

