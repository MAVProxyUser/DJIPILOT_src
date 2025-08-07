package org.objectweb.asm.signature;

public class SignatureReader {
    private final String a;

    public SignatureReader(String s) {
    }

    private static int a(String s, int v, SignatureVisitor signatureVisitor0) {
    }

    public void accept(SignatureVisitor signatureVisitor0) {
        String s = this.a;
        int v = s.length();
        int v1 = 0;
        if(s.charAt(0) == 60) {
            v1 = 2;
            do {
            label_5:
                int v2 = s.indexOf(58, v1);
                signatureVisitor0.visitFormalTypeParameter(s.substring(v1 - 1, v2));
                int v3 = v2 + 1;
                switch(s.charAt(v3)) {
                    case 76: 
                    case 84: 
                    case 91: {
                        v3 = SignatureReader.a(s, v3, signatureVisitor0.visitClassBound());
                    }
                }
                while(true) {
                    v1 = v3 + 1;
                    int v4 = s.charAt(v3);
                    if(v4 != 58) {
                        break;
                    }
                    v3 = SignatureReader.a(s, v1, signatureVisitor0.visitInterfaceBound());
                }
                if(v4 != 62) {
                    goto label_5;
                }
                break;
            }
            while(true);
        }
        if(s.charAt(v1) == 40) {
            int v5;
            for(v5 = v1 + 1; s.charAt(v5) != 41; v5 = SignatureReader.a(s, v5, signatureVisitor0.visitParameterType())) {
            }
            int v6 = v5 + 1;
            for(SignatureVisitor signatureVisitor1 = signatureVisitor0.visitReturnType(); true; signatureVisitor1 = signatureVisitor0.visitExceptionType()) {
                int v7 = SignatureReader.a(s, v6, signatureVisitor1);
                if(v7 >= v) {
                    return;
                }
                v6 = v7 + 1;
            }
        }
        else {
            for(SignatureVisitor signatureVisitor2 = signatureVisitor0.visitSuperclass(); true; signatureVisitor2 = signatureVisitor0.visitInterface()) {
                v1 = SignatureReader.a(s, v1, signatureVisitor2);
                if(v1 >= v) {
                    return;
                }
            }
        }
    }

    public void acceptType(SignatureVisitor signatureVisitor0) {
    }
}

