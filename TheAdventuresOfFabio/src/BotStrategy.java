public interface BotStrategy {
    CommandType decideCommand(BotPlayer bot, char[][] lastLookView);
}
