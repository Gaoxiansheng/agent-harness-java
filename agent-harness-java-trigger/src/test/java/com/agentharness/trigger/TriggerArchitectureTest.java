package com.agentharness.trigger;

import com.agentharness.api.response.Response;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.core.domain.JavaMethod;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import org.junit.jupiter.api.Test;

class TriggerArchitectureTest {

    @Test
    void triggerMustOnlyDependOnApiAndCase() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness");

        ArchRuleDefinition.noClasses()
                .that().resideInAPackage("com.agentharness.trigger..")
                .should().dependOnClassesThat().resideInAnyPackage(
                        "com.agentharness.domain..",
                        "com.agentharness.infrastructure.."
                )
                .check(classes);
    }

    @Test
    void triggerFacadeMethodsMustReturnResponseWrapper() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness");

        ArchRuleDefinition.methods()
                .that().areDeclaredInClassesThat()
                .resideInAnyPackage(
                        "com.agentharness.trigger.service",
                        "com.agentharness.trigger.service.command",
                        "com.agentharness.trigger.service.query"
                )
                .and().areDeclaredInClassesThat().haveSimpleNameEndingWith("Api")
                .and().arePublic()
                .should().haveRawReturnType(Response.class)
                .check(classes);
    }

    @Test
    void triggerHttpMethodsMustReturnResponseWrapperOrSse() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness");

        ArchRuleDefinition.methods()
                .that().arePublic().and().areDeclaredInClassesThat()
                .resideInAnyPackage(
                        "com.agentharness.trigger.http",
                        "com.agentharness.trigger.http.command",
                        "com.agentharness.trigger.http.query"
                )
                .should(new ArchCondition<>("return Response or SseEmitter") {
                    @Override
                    public void check(JavaMethod method, ConditionEvents events) {
                        String returnType = method.getRawReturnType().getName();
                        boolean allowed = returnType.equals(Response.class.getName())
                                || returnType.equals(SseEmitter.class.getName());
                        events.add(SimpleConditionEvent.satisfied(
                                allowed,
                                method.getFullName() + (allowed ? " is allowed" : " is not allowed")
                        ));
                    }
                })
                .check(classes);
    }
}
