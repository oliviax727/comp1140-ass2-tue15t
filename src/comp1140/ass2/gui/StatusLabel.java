package comp1140.ass2.gui;

import comp1140.ass2.model.Agent;
import comp1140.ass2.model.Result;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;

/**
 * Label that will display the status of the Cublino game
 * TODO @Andrew - make it nice :)
 *  I think this should be more obvious as well; something that the user can
 *  easily see whose turn it is.
 * @author Zack
 */
public class StatusLabel extends Label {

    /**
     * Constructs new StatusLabel
     * @param agent the agent to write the status for, or null for an empty
     *              label
     */
    StatusLabel(Agent agent) {
        super("");
        if (agent != null) updateForAgent(agent);
        setStyle("-fx-font-family: Nunito; -fx-font-size: 24; -fx-font-weight: bold;");
        setTextFill(Color.WHITE);
        setLayoutX(245);
        setLayoutY(608);
        setAlignment(Pos.BOTTOM_LEFT);
    }

    /**
     * Updates the label for a given agent by displaying a message appropriate
     * to the fact that it is that agent's turn.
     * @param agent the agent to update text for
     */
    public void updateForAgent(Agent agent) {
        String player = agent.getPlayer().toNotCapsString();
        if (agent.getAi() == null)
            setText(player + ", please make a move.");
        else
            setText("AI is making a move for " + player+".");
    }

    public void updateForResult(Result result) {
        // TODO Make this more user-friendly
        setText(result.toString());
    }
}

