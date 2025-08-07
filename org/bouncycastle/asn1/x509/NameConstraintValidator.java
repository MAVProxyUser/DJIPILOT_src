package org.bouncycastle.asn1.x509;

public interface NameConstraintValidator {
    void addExcludedSubtree(GeneralSubtree arg1);

    void checkExcluded(GeneralName arg1) throws NameConstraintValidatorException;

    void checkPermitted(GeneralName arg1) throws NameConstraintValidatorException;

    void intersectEmptyPermittedSubtree(int arg1);

    void intersectPermittedSubtree(GeneralSubtree arg1);

    void intersectPermittedSubtree(GeneralSubtree[] arg1);
}

