public interface BotStrategy {
    // interface to decide the bot's next move for both Z and M bots
    CommandType decideCommand(BotPlayer bot, char[][] lastLookView);
}
