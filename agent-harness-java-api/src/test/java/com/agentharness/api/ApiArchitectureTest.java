package com.agentharness.api;

import com.agentharness.api.response.Response;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import org.junit.jupiter.api.Test;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

class ApiArchitectureTest {

    @Test
    void apiMustNotDependOnDomainOrInfrastructure() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness");

        ArchRuleDefinition.noClasses()
                .that().resideInAPackage("com.agentharness.api..")
                .should().dependOnClassesThat().resideInAnyPackage(
                        "com.agentharness.domain..",
                        "com.agentharness.infrastructure.."
                )
                .check(classes);
    }

    @Test
    void apiContractsMustUseDtoNaming() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness.api");

        ArchRuleDefinition.classes()
                .that().resideInAPackage("com.agentharness.api.dto")
                .should().haveSimpleNameEndingWith("DTO")
                .check(classes);
    }

    @Test
    void apiResponseMustOnlyContainWrappers() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness.api");

        ArchRuleDefinition.classes()
                .that().resideInAPackage("com.agentharness.api.response")
                .should().haveSimpleName("Response")
                .orShould().haveSimpleName("ResponsePage")
                .check(classes);
    }

    @Test
    void apiInterfaceMethodsMustReturnResponseWrapper() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness.api");

        ArchRuleDefinition.methods()
                .that().areDeclaredInClassesThat().resideInAPackage("com.agentharness.api")
                .should().haveRawReturnType(Response.class)
                .check(classes);
    }

    @Test
    void streamContractsMustReturnSseEmitter() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness.api.stream");

        ArchRuleDefinition.methods()
                .that().areDeclaredInClassesThat()
                .resideInAPackage("com.agentharness.api.stream")
                .should().haveRawReturnType(SseEmitter.class)
                .check(classes);
    }
}
