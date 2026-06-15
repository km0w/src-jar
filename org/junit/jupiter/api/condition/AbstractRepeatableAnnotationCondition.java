/*
 * Decompiled with CFR 0.152.
 */
package org.junit.jupiter.api.condition;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.util.Optional;
import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.commons.util.AnnotationUtils;

abstract class AbstractRepeatableAnnotationCondition<A extends Annotation>
implements ExecutionCondition {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());
    private final Class<A> annotationType;

    AbstractRepeatableAnnotationCondition(Class<A> annotationType) {
        this.annotationType = annotationType;
    }

    @Override
    public final ConditionEvaluationResult evaluateExecutionCondition(ExtensionContext context) {
        Optional<AnnotatedElement> optionalElement = context.getElement();
        if (optionalElement.isPresent()) {
            AnnotatedElement annotatedElement = optionalElement.get();
            return AnnotationUtils.findRepeatableAnnotations(annotatedElement, this.annotationType).stream().map(annotation -> {
                ConditionEvaluationResult result2 = this.evaluate(annotation);
                this.logResult(annotation, annotatedElement, result2);
                return result2;
            }).filter(ConditionEvaluationResult::isDisabled).findFirst().orElse(this.getNoDisabledConditionsEncounteredResult());
        }
        return this.getNoDisabledConditionsEncounteredResult();
    }

    protected abstract ConditionEvaluationResult evaluate(A var1);

    protected abstract ConditionEvaluationResult getNoDisabledConditionsEncounteredResult();

    private void logResult(A annotation, AnnotatedElement annotatedElement, ConditionEvaluationResult result2) {
        this.logger.trace(() -> String.format("Evaluation of %s on [%s] resulted in: %s", annotation, annotatedElement, result2));
    }
}

