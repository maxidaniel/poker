package de.htwg.se.poker

import com.tngtech.archunit.core.domain.JavaClasses
import com.tngtech.archunit.core.importer.{ClassFileImporter, ImportOption, Location}
import com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses
import com.tngtech.archunit.library.Architectures.layeredArchitecture
import com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices
import org.scalatest.wordspec.AnyWordSpec

// Prueft die Architektur-Regeln als Tests: Bricht jemand eine Regel, wird sbt test rot.
class ArchitectureSpec extends AnyWordSpec {
  // Testklassen duerfen alles kennen, deshalb werden sie nicht geprueft.
  // (DO_NOT_INCLUDE_TESTS von ArchUnit kennt den Ordner von sbt nicht.)
  val noTests: ImportOption = (location: Location) => !location.contains("/test-classes/")

  val classes: JavaClasses = new ClassFileImporter()
    .withImportOption(noTests)
    .importPackages("de.htwg.se.poker")

  "The MVC architecture" should {
    "have a model that knows neither controller nor view" in {
      noClasses().that().resideInAPackage("..model..")
        .should().dependOnClassesThat().resideInAnyPackage("..controller..", "..aview..")
        .check(classes)
    }
    "have a controller that does not know the view" in {
      noClasses().that().resideInAPackage("..controller..")
        .should().dependOnClassesThat().resideInAPackage("..aview..")
        .check(classes)
    }
    "only be used from top to bottom: view -> controller -> model" in {
      layeredArchitecture().consideringOnlyDependenciesInLayers()
        .layer("View").definedBy("..aview..")
        .layer("Controller").definedBy("..controller..")
        .layer("Model").definedBy("..model..")
        .whereLayer("View").mayNotBeAccessedByAnyLayer()
        .whereLayer("Controller").mayOnlyBeAccessedByLayers("View")
        .whereLayer("Model").mayOnlyBeAccessedByLayers("Controller")
        .check(classes)
    }
    "have no cycles between its packages" in {
      slices().matching("de.htwg.se.poker.(*)..")
        .should().beFreeOfCycles()
        .check(classes)
    }
  }

  "The components" should {
    "hide the implementation of the controller" in {
      noClasses().that().resideOutsideOfPackage("..controllerComponent..")
        .should().dependOnClassesThat().resideInAPackage("..controllerBaseImpl..")
        .check(classes)
    }
    "hide the implementation of the table" in {
      noClasses().that().resideOutsideOfPackage("..tableComponent..")
        .should().dependOnClassesThat().resideInAPackage("..tableBaseImpl..")
        .check(classes)
    }
  }
}
