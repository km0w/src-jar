/*
 * Decompiled with CFR 0.152.
 */
package org.apache.fontbox.cff;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.apache.fontbox.cff.CharStringCommand;
import org.apache.fontbox.cff.Type1CharString;
import org.apache.fontbox.type1.Type1CharStringReader;

public class Type2CharString
extends Type1CharString {
    private float defWidthX = 0.0f;
    private float nominalWidthX = 0.0f;
    private int pathCount = 0;
    private final int gid;

    public Type2CharString(Type1CharStringReader font, String fontName, String glyphName, int gid, List<Object> sequence2, int defaultWidthX, int nomWidthX) {
        super(font, fontName, glyphName);
        this.gid = gid;
        this.defWidthX = defaultWidthX;
        this.nominalWidthX = nomWidthX;
        this.convertType1ToType2(sequence2);
    }

    public int getGID() {
        return this.gid;
    }

    private void convertType1ToType2(List<Object> sequence2) {
        this.pathCount = 0;
        ArrayList numbers = new ArrayList();
        sequence2.forEach(obj -> {
            if (obj instanceof CharStringCommand) {
                List<Number> results = this.convertType2Command(numbers, (CharStringCommand)obj);
                numbers.clear();
                numbers.addAll(results);
            } else {
                numbers.add((Number)obj);
            }
        });
    }

    private List<Number> convertType2Command(List<Number> numbers, CharStringCommand command2) {
        CharStringCommand.Type2KeyWord type2KeyWord = command2.getType2KeyWord();
        if (type2KeyWord == null) {
            this.addCommand(numbers, command2);
            return Collections.emptyList();
        }
        switch (type2KeyWord) {
            case HSTEM: 
            case HSTEMHM: 
            case VSTEM: 
            case VSTEMHM: 
            case HINTMASK: 
            case CNTRMASK: {
                numbers = this.clearStack(numbers, numbers.size() % 2 != 0);
                this.expandStemHints(numbers, type2KeyWord == CharStringCommand.Type2KeyWord.HSTEM || type2KeyWord == CharStringCommand.Type2KeyWord.HSTEMHM);
                break;
            }
            case HMOVETO: 
            case VMOVETO: {
                numbers = this.clearStack(numbers, numbers.size() > 1);
                this.markPath();
                this.addCommand(numbers, command2);
                break;
            }
            case RLINETO: {
                this.addCommandList(Type2CharString.split(numbers, 2), command2);
                break;
            }
            case HLINETO: 
            case VLINETO: {
                this.addAlternatingLine(numbers, type2KeyWord == CharStringCommand.Type2KeyWord.HLINETO);
                break;
            }
            case RRCURVETO: {
                this.addCommandList(Type2CharString.split(numbers, 6), command2);
                break;
            }
            case ENDCHAR: {
                numbers = this.clearStack(numbers, numbers.size() == 5 || numbers.size() == 1);
                this.closeCharString2Path();
                if (numbers.size() == 4) {
                    numbers.add(0, 0);
                    this.addCommand(numbers, CharStringCommand.getInstance(12, 6));
                    break;
                }
                this.addCommand(numbers, command2);
                break;
            }
            case RMOVETO: {
                numbers = this.clearStack(numbers, numbers.size() > 2);
                this.markPath();
                this.addCommand(numbers, command2);
                break;
            }
            case HVCURVETO: 
            case VHCURVETO: {
                this.addAlternatingCurve(numbers, type2KeyWord == CharStringCommand.Type2KeyWord.HVCURVETO);
                break;
            }
            case HFLEX: {
                if (numbers.size() < 7) break;
                List<Number> first2 = Arrays.asList(numbers.get(0), 0, numbers.get(1), numbers.get(2), numbers.get(3), 0);
                List<Number> second2 = Arrays.asList(numbers.get(4), 0, numbers.get(5), Float.valueOf(-numbers.get(2).floatValue()), numbers.get(6), 0);
                this.addCommandList(Arrays.asList(first2, second2), CharStringCommand.COMMAND_RRCURVETO);
                break;
            }
            case FLEX: {
                List<Number> first3 = numbers.subList(0, 6);
                List<Number> second3 = numbers.subList(6, 12);
                this.addCommandList(Arrays.asList(first3, second3), CharStringCommand.COMMAND_RRCURVETO);
                break;
            }
            case HFLEX1: {
                if (numbers.size() < 9) break;
                List<Number> first4 = Arrays.asList(numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), numbers.get(4), 0);
                List<Number> second4 = Arrays.asList(numbers.get(5), 0, numbers.get(6), numbers.get(7), numbers.get(8), 0);
                this.addCommandList(Arrays.asList(first4, second4), CharStringCommand.COMMAND_RRCURVETO);
                break;
            }
            case FLEX1: {
                int dx = 0;
                int dy = 0;
                for (int i2 = 0; i2 < 5; ++i2) {
                    dx += numbers.get(i2 * 2).intValue();
                    dy += numbers.get(i2 * 2 + 1).intValue();
                }
                List<Number> first5 = numbers.subList(0, 6);
                boolean dxIsBigger = Math.abs(dx) > Math.abs(dy);
                List<Number> second5 = Arrays.asList(numbers.get(6), numbers.get(7), numbers.get(8), numbers.get(9), dxIsBigger ? (Number)numbers.get(10) : (Number)(-dx), dxIsBigger ? (Number)(-dy) : (Number)numbers.get(10));
                this.addCommandList(Arrays.asList(first5, second5), CharStringCommand.COMMAND_RRCURVETO);
                break;
            }
            case RCURVELINE: {
                if (numbers.size() < 2) break;
                this.addCommandList(Type2CharString.split(numbers.subList(0, numbers.size() - 2), 6), CharStringCommand.COMMAND_RRCURVETO);
                this.addCommand(numbers.subList(numbers.size() - 2, numbers.size()), CharStringCommand.COMMAND_RLINETO);
                break;
            }
            case RLINECURVE: {
                if (numbers.size() < 6) break;
                this.addCommandList(Type2CharString.split(numbers.subList(0, numbers.size() - 6), 2), CharStringCommand.COMMAND_RLINETO);
                this.addCommand(numbers.subList(numbers.size() - 6, numbers.size()), CharStringCommand.COMMAND_RRCURVETO);
                break;
            }
            case HHCURVETO: 
            case VVCURVETO: {
                this.addCurve(numbers, type2KeyWord == CharStringCommand.Type2KeyWord.HHCURVETO);
                break;
            }
            default: {
                this.addCommand(numbers, command2);
            }
        }
        return Collections.emptyList();
    }

    private List<Number> clearStack(List<Number> numbers, boolean flag) {
        if (this.isSequenceEmpty()) {
            if (flag) {
                this.addCommand(Arrays.asList(0, Float.valueOf(numbers.get(0).floatValue() + this.nominalWidthX)), CharStringCommand.COMMAND_HSBW);
                numbers = numbers.subList(1, numbers.size());
            } else {
                this.addCommand(Arrays.asList(0, Float.valueOf(this.defWidthX)), CharStringCommand.COMMAND_HSBW);
            }
        }
        return numbers;
    }

    private void expandStemHints(List<Number> numbers, boolean horizontal) {
    }

    private void markPath() {
        if (this.pathCount > 0) {
            this.closeCharString2Path();
        }
        ++this.pathCount;
    }

    private void closeCharString2Path() {
        CharStringCommand command2;
        CharStringCommand charStringCommand = command2 = this.pathCount > 0 ? (CharStringCommand)this.getLastSequenceEntry() : null;
        if (command2 != null && command2.getType1KeyWord() != CharStringCommand.Type1KeyWord.CLOSEPATH) {
            this.addCommand(Collections.emptyList(), CharStringCommand.COMMAND_CLOSEPATH);
        }
    }

    private void addAlternatingLine(List<Number> numbers, boolean horizontal) {
        while (!numbers.isEmpty()) {
            this.addCommand(numbers.subList(0, 1), horizontal ? CharStringCommand.COMMAND_HLINETO : CharStringCommand.COMMAND_VLINETO);
            numbers = numbers.subList(1, numbers.size());
            horizontal = !horizontal;
        }
    }

    private void addAlternatingCurve(List<Number> numbers, boolean horizontal) {
        while (numbers.size() >= 4) {
            boolean last2;
            boolean bl = last2 = numbers.size() == 5;
            if (horizontal) {
                this.addCommand(Arrays.asList(numbers.get(0), 0, numbers.get(1), numbers.get(2), last2 ? (Number)numbers.get(4) : (Number)0, numbers.get(3)), CharStringCommand.COMMAND_RRCURVETO);
            } else {
                this.addCommand(Arrays.asList(0, numbers.get(0), numbers.get(1), numbers.get(2), numbers.get(3), last2 ? (Number)numbers.get(4) : (Number)0), CharStringCommand.COMMAND_RRCURVETO);
            }
            numbers = numbers.subList(last2 ? 5 : 4, numbers.size());
            horizontal = !horizontal;
        }
    }

    private void addCurve(List<Number> numbers, boolean horizontal) {
        while (numbers.size() >= 4) {
            boolean first2;
            boolean bl = first2 = numbers.size() % 4 == 1;
            if (horizontal) {
                this.addCommand(Arrays.asList(numbers.get(first2 ? 1 : 0), first2 ? (Number)numbers.get(0) : (Number)0, numbers.get(first2 ? 2 : 1), numbers.get(first2 ? 3 : 2), numbers.get(first2 ? 4 : 3), 0), CharStringCommand.COMMAND_RRCURVETO);
            } else {
                this.addCommand(Arrays.asList(first2 ? (Number)numbers.get(0) : (Number)0, numbers.get(first2 ? 1 : 0), numbers.get(first2 ? 2 : 1), numbers.get(first2 ? 3 : 2), 0, numbers.get(first2 ? 4 : 3)), CharStringCommand.COMMAND_RRCURVETO);
            }
            numbers = numbers.subList(first2 ? 5 : 4, numbers.size());
        }
    }

    private void addCommandList(List<List<Number>> numbers, CharStringCommand command2) {
        numbers.forEach(ns -> this.addCommand((List<Number>)ns, command2));
    }

    private static <E> List<List<E>> split(List<E> list, int size) {
        int listSize = list.size() / size;
        ArrayList<List<List<E>>> result2 = new ArrayList<List<List<E>>>(listSize);
        for (int i2 = 0; i2 < listSize; ++i2) {
            result2.add(list.subList(i2 * size, (i2 + 1) * size));
        }
        return result2;
    }
}

