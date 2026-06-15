/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apiguardian.api.API
 *  org.apiguardian.api.API$Status
 */
package org.junit.jupiter.engine.execution;

import org.apiguardian.api.API;
import org.junit.jupiter.api.extension.ConditionEvaluationResult;
import org.junit.jupiter.api.extension.ExecutionCondition;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.engine.config.JupiterConfiguration;
import org.junit.jupiter.engine.execution.ConditionEvaluationException;
import org.junit.jupiter.engine.extension.ExtensionRegistry;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.junit.platform.commons.util.StringUtils;

@API(status=API.Status.INTERNAL, since="5.0")
public class ConditionEvaluator {
    private static final Logger logger = LoggerFactory.getLogger(ConditionEvaluator.class);
    private static final ConditionEvaluationResult ENABLED = ConditionEvaluationResult.enabled("No 'disabled' conditions encountered");

    public ConditionEvaluationResult evaluate(ExtensionRegistry extensionRegistry, JupiterConfiguration configuration, ExtensionContext context) {
        return extensionRegistry.stream(ExecutionCondition.class).filter(configuration.getExecutionConditionFilter()).map(condition -> this.evaluate((ExecutionCondition)condition, context)).filter(ConditionEvaluationResult::isDisabled).findFirst().orElse(ENABLED);
    }

    private ConditionEvaluationResult evaluate(ExecutionCondition condition, ExtensionContext context) {
        try {
            ConditionEvaluationResult result2 = condition.evaluateExecutionCondition(context);
            this.logResult(condition.getClass(), result2, context);
            return result2;
        }
        catch (Exception ex) {
            throw this.evaluationException(condition.getClass(), ex);
        }
    }

    private void logResult(Class<?> conditionType, ConditionEvaluationResult result2, ExtensionContext context) {
        logger.trace(() -> String.format("Evaluation of condition [%s] on [%s] resulted in: %s", conditionType.getName(), context.getElement().get(), result2));
    }

    private ConditionEvaluationException evaluationException(Class<?> conditionType, Exception ex) {
        String cause = StringUtils.isNotBlank(ex.getMessage()) ? ": " + ex.getMessage() : "";
        return new ConditionEvaluationException(String.format("Failed to evaluate condition [%s]%s", conditionType.getName(), cause), ex);
    }
}

