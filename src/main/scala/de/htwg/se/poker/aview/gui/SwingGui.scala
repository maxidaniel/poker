package de.htwg.se.poker.aview.gui

import com.google.inject.Inject
import scala.swing._
import scala.util.{Success, Try}
import de.htwg.se.poker.controller.controllerComponent.{CardView, ControllerInterface, PlayerView}
import de.htwg.se.poker.util.Observer

// Die GUI ist - genau wie die Tui - ein Observer des Controllers.
// Sie aendert den Tisch nie selbst, sondern ruft nur den Controller auf.
class SwingGui @Inject() (controller: ControllerInterface) extends MainFrame with Observer {
  controller.add(this)
  title = "Poker - Texas Hold'em"

  // Anzeige: Pot, Board-Karten, Spieler
  val potLabel = new Label
  val boardPanel = new FlowPanel
  val playersPanel = new BoxPanel(Orientation.Vertical)

  // Eingabe: Betrag und Meldungen
  val amountField = new TextField("50", 5)
  val messageLabel = new Label(" ")

  // Buttons: jeder Button bekommt eine anonyme Funktion, die den Controller aufruft
  val newRoundButton = Button("Neue Runde") { controller.newRound() }
  val flopButton = Button("Flop") { controller.flop() }
  val turnButton = Button("Turn") { controller.turn() }
  val riverButton = Button("River") { controller.river() }
  val betButton = Button("Setzen") { bet() }
  val undoButton = Button("Undo") { controller.undo() }
  val redoButton = Button("Redo") { controller.redo() }

  contents = new BorderPanel {
    add(new BoxPanel(Orientation.Vertical) {
      contents += potLabel
      contents += boardPanel
    }, BorderPanel.Position.North)
    add(playersPanel, BorderPanel.Position.Center)
    add(new BoxPanel(Orientation.Vertical) {
      contents += new FlowPanel(newRoundButton, flopButton, turnButton, riverButton)
      contents += new FlowPanel(new Label("Betrag:"), amountField, betButton, undoButton, redoButton)
      contents += messageLabel
    }, BorderPanel.Position.South)
    preferredSize = new Dimension(650, 400)
  }

  redraw()
  pack()
  centerOnScreen()
  open()

  def bet(): Unit = Try(amountField.text.trim.toInt) match {
    case Success(value) if value > 0 =>
      messageLabel.text = " "
      controller.bet(value)
    case _ => messageLabel.text = s"Ungültiger Betrag: ${amountField.text}"
  }

  // Wird vom Controller nach jeder Aenderung aufgerufen: Fenster neu zeichnen.
  override def update(): Unit = redraw()

  def redraw(): Unit = {
    potLabel.text = s"Pot: ${controller.pot}"
    boardPanel.contents.clear()
    boardPanel.contents ++= cardLabels(controller.board)
    playersPanel.contents.clear()
    val players = controller.players
    playersPanel.contents ++= players.map(player => playerPanel(player))
    boardPanel.revalidate()
    playersPanel.revalidate()
    repaint()
  }

  def playerPanel(player: PlayerView): FlowPanel = new FlowPanel {
    contents += new Label(s"${player.name} (${player.chips} Chips):")
    contents ++= cardLabels(player.hand)
  }

  def cardLabels(cards: List[CardView]): List[Label] = {
    val labels = cards.map(card => cardLabel(card))
    if (labels.isEmpty) labels.appended(new Label("-")) else labels
  }

  def cardLabel(card: CardView): Label = new Label(card.text) {
    font = new java.awt.Font("SansSerif", java.awt.Font.BOLD, 28)
    foreground = if (card.isRed) java.awt.Color.RED else java.awt.Color.BLACK
  }
}
