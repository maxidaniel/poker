package de.htwg.se.poker

import com.google.inject.{AbstractModule, Provides, Singleton}
import de.htwg.se.poker.controller.controllerComponent.ControllerInterface
import de.htwg.se.poker.model.tableComponent.TableInterface

// Die eine Stelle, an der steht, welches Interface welche Instanz bekommt.
class PokerModule extends AbstractModule {
  override def configure(): Unit =
    bind(classOf[TableInterface]).toInstance(TableInterface("Alex Max".split(" ").toList))

  // Guice reicht den Tisch von oben hier hinein.
  // Singleton: Tui und GUI muessen denselben Controller bekommen.
  @Provides
  @Singleton
  def controller(table: TableInterface): ControllerInterface = ControllerInterface(table)
}
