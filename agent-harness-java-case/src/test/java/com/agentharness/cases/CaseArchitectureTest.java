package com.agentharness.cases;

import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition;
import org.junit.jupiter.api.Test;

class CaseArchitectureTest {

    @Test
    void casesMustNotDependOnInfrastructure() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness");

        ArchRuleDefinition.noClasses()
                .that().resideInAPackage("com.agentharness.cases..")
                .should().dependOnClassesThat().resideInAnyPackage(
                        "com.agentharness.infrastructure.."
                )
                .check(classes);
    }

    @Test
    void casesMustNotDeclareBusinessObjects() {
        var classes = new ClassFileImporter()
                .withImportOption(new ImportOption.DoNotIncludeTests())
                .importPackages("com.agentharness.cases");

        ArchRuleDefinition.noClasses()
                .that().resideInAPackage("com.agentharness.cases..")
                .and().doNotHaveFullyQualifiedName(
                        "com.agentharness.cases.plugin.lifecycle.PluginRuntimeCommand")
                .should().haveSimpleNameEndingWith("Command")
                .orShould().haveSimpleNameEndingWith("Result")
                .orShould().haveSimpleNameEndingWith("View")
                .orShould().haveSimpleNameEndingWith("Query")
                .check(classes);
    }
}
