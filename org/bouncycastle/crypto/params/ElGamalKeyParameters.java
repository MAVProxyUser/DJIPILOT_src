package org.bouncycastle.crypto.params;

public class ElGamalKeyParameters extends AsymmetricKeyParameter {
    private ElGamalParameters params;

    protected ElGamalKeyParameters(boolean z, ElGamalParameters elGamalParameters0) {
        super(z);
        this.params = elGamalParameters0;
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof ElGamalKeyParameters)) {
            return false;
        }
        ElGamalParameters elGamalParameters0 = this.params;
        ElGamalParameters elGamalParameters1 = ((ElGamalKeyParameters)object0).getParameters();
        return elGamalParameters0 == null ? elGamalParameters1 == null : elGamalParameters0.equals(elGamalParameters1);
    }

    public ElGamalParameters getParameters() {
        return this.params;
    }

    @Override
    public int hashCode() {
    }
}

