package com.mapbox.mapboxsdk.style.expressions;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.mapbox.geojson.GeoJson;
import com.mapbox.geojson.Polygon;
import com.mapbox.mapboxsdk.style.layers.PropertyValue;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Expression {
    public static class Array {
    }

    public static final class Converter {
        private static final Gson gson;

        static {
        }

        public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonElement jsonElement0) {
        }

        public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonArray jsonArray0) {
        }

        private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonPrimitive jsonPrimitive0) {
        }

        private static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsonPrimitive jsonPrimitive0) {
        }

        public static Expression rc(String s) {
        }
    }

    public static class ExpressionLiteral extends Expression implements ValueExpression {
        protected Object inM;

        public ExpressionLiteral(Object object0) {
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression$ValueExpression
        public Object cxA() {
            Object object0 = this.inM;
            if(!(object0 instanceof PropertyValue)) {
                return (object0 instanceof ExpressionLiteral) ? ((ExpressionLiteral)object0).cxA() : object0;
            }
            throw new IllegalArgumentException("PropertyValue are not allowed as an expression literal, use value instead.");
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            if(object0 != null && this.getClass() == object0.getClass()) {
                if(!super.equals(object0)) {
                    return false;
                }
                Object object1 = this.inM;
                Object object2 = ((ExpressionLiteral)object0).inM;
                return object1 != null ? object1.equals(object2) : object2 == null;
            }
            return false;
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression
        public int hashCode() {
        }

        private static String rd(String s) {
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression
        public Object[] toArray() {
            return new Object[]{"literal", this.inM};
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression
        public String toString() {
        }
    }

    static class ExpressionLiteralArray extends ExpressionLiteral {
        ExpressionLiteralArray(Object[] arr_object) {
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression$ExpressionLiteral
        public boolean equals(Object object0) {
            if(this == object0) {
                return true;
            }
            return object0 == null || this.getClass() != object0.getClass() ? false : Arrays.equals(((Object[])this.inM), ((Object[])((ExpressionLiteralArray)object0).inM));
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression$ExpressionLiteral
        public String toString() {
        }
    }

    static class ExpressionMap extends Expression implements ValueExpression {
        private Map map;

        ExpressionMap(Map map0) {
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression$ValueExpression
        public Object cxA() {
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression
        public boolean equals(Object object0) {
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression
        public int hashCode() {
            int v = super.hashCode() * 0x1F;
            return this.map == null ? v : v + this.map.hashCode();
        }

        @Override  // com.mapbox.mapboxsdk.style.expressions.Expression
        public String toString() {
        }
    }

    public static class FormatEntry {
        private Expression inN;
        private FormatOption[] inO;

        FormatEntry(Expression expression0, FormatOption[] arr_expression$FormatOption) {
            this.inN = expression0;
            this.inO = arr_expression$FormatOption;
        }

        static FormatOption[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FormatEntry expression$FormatEntry0) {
        }

        static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FormatEntry expression$FormatEntry0) {
        }
    }

    public static class FormatOption extends Option {
        FormatOption(String s, Expression expression0) {
        }

        public static FormatOption BR(int v) {
        }

        public static FormatOption Illlllllll(double f) {
        }

        public static FormatOption Kkkkkk(Expression expression0) {
        }

        public static FormatOption Kkkkkkk(Expression expression0) {
            return new FormatOption("text-font", expression0);
        }

        public static FormatOption Kkkkkkkk(Expression expression0) {
        }

        public static FormatOption Www(String[] arr_s) {
        }
    }

    public static class Interpolator extends Expression {
        Interpolator(String s, Expression[] arr_expression) {
        }
    }

    public static class NumberFormatOption extends Option {
        NumberFormatOption(String s, Expression expression0) {
            super(s, expression0);
        }

        public static NumberFormatOption BS(int v) {
            return new NumberFormatOption("min-fraction-digits", Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v)));
        }

        public static NumberFormatOption BT(int v) {
        }

        public static NumberFormatOption Kk(Expression expression0) {
        }

        public static NumberFormatOption Kkk(Expression expression0) {
        }

        public static NumberFormatOption Kkkk(Expression expression0) {
        }

        public static NumberFormatOption Kkkkk(Expression expression0) {
        }

        public static NumberFormatOption re(String s) {
        }

        public static NumberFormatOption rf(String s) {
        }
    }

    static class Option {
        Expression inP;
        String type;

        Option(String s, Expression expression0) {
        }
    }

    public static class Stop {
        private Object inQ;
        private Object value;

        Stop(Object object0, Object object1) {
        }

        static Expression[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Stop[] arr_expression$Stop) {
        }
    }

    interface ValueExpression {
        Object cxA();
    }

    private final String inK;
    private final Expression[] inL;

    Expression() {
    }

    public Expression(String s, Expression[] arr_expression) {
    }

    public static Expression BQ(int v) {
    }

    public static Interpolator Kkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkkkkkk(Expression expression0) {
    }

    public static FormatEntry Kkkkkkkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkkkkkkkk(Expression expression0) {
        return new Expression("typeof", new Expression[]{expression0});
    }

    public static Expression Kkkkkkkkkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkkkkkkkkkk(Expression expression0) {
    }

    public static Stop Kkkkkkkkkkkkkkkkkkkkk(Object object0, Object object1) {
        return new Stop(object0, object1);
    }

    public static Expression Kkkkkkkkkkkkkkkkkkkkk(Expression expression0) {
        return new Expression("upcase", new Expression[]{expression0});
    }

    public static Expression Kkkkkkkkkkkkkkkkkkkkkk(Expression expression0) {
        return new Expression("is-supported-script", new Expression[]{expression0});
    }

    public static Expression Kkkkkkkkkkkkkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkkkkkkkkkkkkkk(Expression expression0) {
        return new Expression("floor", new Expression[]{expression0});
    }

    public static Expression Kkkkkkkkkkkkkkkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Kkkkkkkkkkkkkkkkkkkkkkkkkk(Expression expression0) {
    }

    public static Expression Www(Expression expression0) {
        return new Expression("round", new Expression[]{expression0});
    }

    public static Expression Wwww(Expression expression0) {
    }

    public static Expression Wwww(boolean z, boolean z1) {
    }

    public static Expression Wwww(String[] arr_s) {
    }

    public static Expression Wwwww(Expression expression0) {
    }

    public static Expression Wwwwww(Expression expression0) {
    }

    public static Expression Wwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwww(Object[] arr_object) {
    }

    public static Expression Wwwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwwwwwww(Expression expression0) {
        return new Expression("ln", new Expression[]{expression0});
    }

    public static Expression Wwwwwwwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwwwww(Expression expression0) {
        return new Expression("length", new Expression[]{expression0});
    }

    public static Expression Wwwwwwwwwwwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwwwwwww(Expression expression0) {
    }

    public static Interpolator Wwwwwwwwwwwwwwwwww(Number number0) {
        return Expression.Kkkkkkkkk(Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number0));
    }

    public static Expression Wwwwwwwwwwwwwwwwww(Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwww(Expression expression0) {
        return new Expression("to-rgba", new Expression[]{expression0});
    }

    public static Expression Wwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwww(Number number0) {
        return Expression.Kkkkkkkkkkkkkkkkkkkkkkkkk(Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number0));
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
        return new Expression("number", arr_expression);
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
        return Expression.Wwwww(Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number0));
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
        return new Expression("has", new Expression[]{expression0, expression1});
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
        return new Expression("get", new Expression[]{expression0, expression1});
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
        return new Expression("max", arr_expression);
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("case-sensitive", expression0);
        hashMap0.put("diacritic-sensitive", expression1);
        hashMap0.put("locale", expression2);
        return new Expression("collator", new Expression[]{new ExpressionMap(hashMap0)});
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
        return new Expression("at", new Expression[]{expression0, expression1});
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
        return Expression.Wwwwwwwww(Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number0));
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
        return Expression.Wwwwwwwwww(Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number0));
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2) {
        return new Expression("<", new Expression[]{expression0, expression1, expression2});
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s) {
        return new Expression(">=", new Expression[]{expression0, Expression.qS(s)});
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
        return new Expression("coalesce", arr_expression);
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
        return Expression.Wwwwwwwwwwww(Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number0));
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number[] arr_number) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
        return new Expression(">", new Expression[]{expression0, expression1});
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number[] arr_number) {
        Expression[] arr_expression = new Expression[arr_number.length];
        for(int v = 0; v < arr_number.length; ++v) {
            arr_expression[v] = Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_number[v]);
        }
        return Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwww(arr_expression);
    }

    public static Interpolator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2, Expression expression3) {
    }

    public static Interpolator Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1, Number number2, Number number3) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Stop[] arr_expression$Stop) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, boolean z) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number[] arr_number) {
    }

    public static FormatEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, FormatOption[] arr_expression$FormatOption) {
    }

    public static FormatEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, FormatOption[] arr_expression$FormatOption) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeoJson geoJson0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator expression$Interpolator0, Expression expression0, Stop[] arr_expression$Stop) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Interpolator expression$Interpolator0, Expression expression0, Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression expression2, Expression expression3) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Stop[] arr_expression$Stop) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Expression expression1, Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Number number0, Stop[] arr_expression$Stop) {
        return Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(expression0, number0, Stop.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_expression$Stop));
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, Number number0, Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, String s, Expression expression1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, boolean z) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression expression0, NumberFormatOption[] arr_expression$NumberFormatOption) {
        HashMap hashMap0 = new HashMap();
        for(int v = 0; v < arr_expression$NumberFormatOption.length; ++v) {
            NumberFormatOption expression$NumberFormatOption0 = arr_expression$NumberFormatOption[v];
            hashMap0.put(expression$NumberFormatOption0.type, expression$NumberFormatOption0.inP);
        }
        return new Expression("number-format", new Expression[]{expression0, new ExpressionMap(hashMap0)});
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Expression expression0) {
        return Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number0), expression0);
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Expression expression0, Stop[] arr_expression$Stop) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Expression expression0, Expression[] arr_expression) {
        return Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(number0), expression0, arr_expression);
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1, Number number2) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1, Number number2, Number number3) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1, Stop[] arr_expression$Stop) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, Number number1, Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number number0, NumberFormatOption[] arr_expression$NumberFormatOption) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Expression expression0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, Locale locale0) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FormatEntry[] arr_expression$FormatEntry) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression) {
    }

    public static Expression Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Number[] arr_number) {
    }

    private static Expression[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Expression[] arr_expression, Expression[] arr_expression1) {
    }

    public static Expression cxp() {
    }

    public static Expression cxq() {
    }

    public static Expression cxr() {
    }

    public static Expression cxs() {
    }

    public static Expression cxt() {
    }

    public static Expression cxu() {
    }

    public static Expression cxv() {
    }

    public static Expression cxw() {
    }

    public static Expression cxx() {
    }

    public static Expression cxy() {
    }

    public static Interpolator cxz() {
    }

    public static Expression eo(Object object0) {
    }

    private static Object[] ep(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return this.inK == null ? Arrays.hashCode(this.inL) : this.inK.hashCode() * 0x1F + Arrays.hashCode(this.inL);
    }

    public static Expression oy(boolean z) {
    }

    public static Expression oz(boolean z) {
    }

    public static Expression qS(String s) {
    }

    public static Expression qT(String s) {
    }

    public static Expression qU(String s) {
        return Expression.Wwwwwwwwwwwwwwww(Expression.qS(s));
    }

    public static Expression qV(String s) {
    }

    public static Expression qW(String s) {
        return new Expression("is-supported-script", new Expression[]{Expression.qS(s)});
    }

    public static Expression qX(String s) {
    }

    public static Expression qY(String s) {
    }

    public static FormatEntry qZ(String s) {
    }

    public static Expression ra(String s) {
        return Expression.Kkkkkkkkkk(Expression.qS(s));
    }

    public static Expression rb(String s) {
    }

    public Object[] toArray() {
    }

    @Override
    public String toString() {
    }
}

