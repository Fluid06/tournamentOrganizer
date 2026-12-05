package app;

import dao.AcquisitionDAO;
import dao.CountryDAO;
import dao.MatchDAO;
import dao.PersonDAO;
import dao.PhaseDAO;
import dao.TeamDAO;
import dao.TournamentDAO;
import dto.AcquisitionHistoryDTO;
import dto.MatchDetailDTO;
import dto.PersonDetailDTO;
import dto.RegisteredTeamDTO;
import dto.TeamWithManagerDTO;
import dto.TournamentWinnerDTO;
import model.Match;
import model.Person;
import model.Team;
import model.Tournament;
import model.TournamentTeam;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

public class Main {

    private static final int FUTURE_TOURNAMENT_ID = 6;
    private static final int OPPONENT_TEAM_ID = 6;
    private static final int QUARTERFINAL_ROUND_ID = 3;
    private static final int FREE_AGENT_ID = 56;
    private static final int EXTERNAL_MANAGER_ID = 1;
    private static final int LOCKED_TEAM_ID = 9;
    private static final int OPEN_TEAM_ID = 12;
    private static final int OPEN_TEAM_PLAYER_ID = 54;
    private static final LocalDate TRANSFER_DATE = LocalDate.of(2026, 12, 5);
    private static final DateTimeFormatter DATE_TIME_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm XXX");

    private final CountryDAO countryDAO = new CountryDAO();
    private final PhaseDAO phaseDAO = new PhaseDAO();
    private final PersonDAO personDAO = new PersonDAO();
    private final TeamDAO teamDAO = new TeamDAO();
    private final TournamentDAO tournamentDAO = new TournamentDAO();
    private final MatchDAO matchDAO = new MatchDAO();
    private final AcquisitionDAO acquisitionDAO = new AcquisitionDAO();

    public static void main(String[] args) {
        try {
            new Main().run();
        } catch (SQLException exception) {
            System.err.println("Databázová chyba: " + exception.getMessage());
            exception.printStackTrace(System.err);
            System.exit(1);
        }
    }

    private void run() throws SQLException {
        System.out.println("Tournament Organizer");
        System.out.println("Databáze: " + config.DatabaseConnection.url());
        System.out.println("Uživatel: " + config.DatabaseConnection.user());

        printCodebooks();
        printWinners();
        runCrudAndRegistration();
        runTransfers();
    }

    private void printCodebooks() throws SQLException {
        header("Číselník zemí");
        countryDAO.findAll().forEach(country -> System.out.println("  " + country));
        countryDAO.findById("CZE").ifPresent(country ->
                System.out.println("findById(CZE) -> " + country));

        header("Číselník fází (phase)");
        phaseDAO.findAll().forEach(phase -> System.out.println("  " + phase));
        phaseDAO.findById(1).ifPresent(phase ->
                System.out.println("findById(1) -> " + phase));
    }

    private void printWinners() throws SQLException {
        header("Vítězové uzavřených finále");
        List<TournamentWinnerDTO> winners = tournamentDAO.findWinners();
        if (winners.isEmpty()) {
            System.out.println("  Žádné dohrané finále.");
            return;
        }
        for (TournamentWinnerDTO winner : winners) {
            System.out.printf("  #%d %s -> %s (tým %d) %d:%d, prizepool %s%n",
                    winner.tournamentId(),
                    winner.tournamentName(),
                    winner.winnerTeamName(),
                    winner.winnerTeamId(),
                    winner.winnerScore(),
                    winner.loserScore(),
                    winner.prizePool() == null ? "-" : winner.prizePool().toString());
        }
    }

    private void runCrudAndRegistration() throws SQLException {
        header("CRUD person / team / match a registrace do turnaje");

        header("TOURNAMENT");

        Tournament tournament = tournamentDAO.findById(FUTURE_TOURNAMENT_ID)
                .orElseThrow(() -> new SQLException("Turnaj " + FUTURE_TOURNAMENT_ID + " v databázi není."));
        System.out.println("Cílový turnaj: " + tournament);

        Integer personId = null;
        Integer teamId = null;
        Integer matchId = null;
        boolean registered = false;
        SQLException failure = null;

        try {
            header("PERSON REGISTRATION");

            personId = personDAO.nextId();
            Person person = new Person(
                    personId,
                    678973148789421321L,
                    "JdbcDemo",
                    "Daniel",
                    "Test",
                    "jdbc.demo@tournament.local",
                    LocalDate.of(2002, 3, 14),
                    "CZE"
            );
            System.out.println("INSERT person, řádků: " + personDAO.create(person));
            printPerson(personDAO.findDetailById(personId));

            System.out.println("UPDATE person, řádků: " + personDAO.update(
                    personId,
                    person.getGameUid(),
                    "JdbcDemoUpdated",
                    "jdbc.demo.updated@tournament.local"
            ));
            printPerson(personDAO.findDetailById(personId));

            header("TEAM CREATION");

            teamId = teamDAO.nextId();
            String teamName = "JDBC Demo";
            Team team = new Team(teamId, teamName, personId);
            System.out.println("INSERT team, řádků: " + teamDAO.create(team));
            printTeam(teamDAO.findWithManager(teamId));

            System.out.println("UPDATE team, řádků: " + teamDAO.update(teamId, teamName + " Renamed", personId));
            printTeam(teamDAO.findWithManager(teamId));

            header("TEAM REGISTRATION");

            System.out.println("Registrace před přihlášením testovacího týmu:");
            printRegistered(tournamentDAO.findRegisteredTeams(FUTURE_TOURNAMENT_ID));
            TournamentTeam registration = new TournamentTeam(
                    FUTURE_TOURNAMENT_ID,
                    teamId,
                    LocalDate.of(2026, 12, 5)
            );
            System.out.println("INSERT tournament_team, řádků: " + tournamentDAO.registerTeam(registration));
            registered = true;
            System.out.println("Registrace po přihlášení:");
            printRegistered(tournamentDAO.findRegisteredTeams(FUTURE_TOURNAMENT_ID));

            header("MATCH CREATION");

            matchId = matchDAO.nextId();
            Match match = new Match(
                    matchId,
                    FUTURE_TOURNAMENT_ID,
                    QUARTERFINAL_ROUND_ID,
                    teamId,
                    OPPONENT_TEAM_ID,
                    null,
                    null,
                    OffsetDateTime.of(2027, 6, 4, 16, 0, 0, 0, ZoneOffset.ofHours(2))
            );
            System.out.println("INSERT match (skóre NULL), řádků: " + matchDAO.create(match));
            printMatches(matchDAO.findByTournament(FUTURE_TOURNAMENT_ID));

            System.out.println("UPDATE match skóre, řádků: " + matchDAO.updateScores(matchId, 3, 1));
            printMatches(matchDAO.findByTournament(FUTURE_TOURNAMENT_ID));
        } catch (SQLException exception) {
            failure = exception;
        } finally {
            header("CLEANUP");
            failure = cleanupCrud(matchId, registered, teamId, personId, failure);
        }

        if (failure != null) {
            throw failure;
        }
    }

    private SQLException cleanupCrud(Integer matchId, boolean registered, Integer teamId, Integer personId,
                                     SQLException failure) {
        System.out.println("Úklid testovacích záznamů:");
        failure = deleteQuietly("match " + matchId, matchId == null ? null : () -> matchDAO.delete(matchId), failure);
        if (registered && teamId != null) {
            int id = teamId;
            failure = deleteQuietly(
                    "registrace týmu " + id,
                    () -> tournamentDAO.unregisterTeam(FUTURE_TOURNAMENT_ID, id),
                    failure
            );
        }
        failure = deleteQuietly("team " + teamId, teamId == null ? null : () -> teamDAO.delete(teamId), failure);
        failure = deleteQuietly("person " + personId, personId == null ? null : () -> personDAO.delete(personId), failure);
        return failure;
    }

    private void runTransfers() throws SQLException {
        header("PROCEDURA transfer_player");

        System.out.println("Historie hráče s dřívějším přestupem (Drazah, id 14):");
        printHistory(acquisitionDAO.findHistoryByPerson(14));

        System.out.println();

        System.out.println("Historie volného hráče FreeAgentKR (id " + FREE_AGENT_ID + ") před testem:");
        List<AcquisitionHistoryDTO> before = acquisitionDAO.findHistoryByPerson(FREE_AGENT_ID);
        printHistory(before);

        header("KONTROLA INTEGRITY PROCEDURY");

        expectFailure(
                "Přestup externího manažera (osoba " + EXTERNAL_MANAGER_ID + " bez game_uid)",
                () -> acquisitionDAO.transferPlayer(EXTERNAL_MANAGER_ID, OPEN_TEAM_ID, TRANSFER_DATE)
        );

        System.out.println();

        expectFailure(
                "Roster lock: přestup do týmu " + LOCKED_TEAM_ID + " během Ostrava Winter Invitational",
                () -> acquisitionDAO.transferPlayer(FREE_AGENT_ID, LOCKED_TEAM_ID, TRANSFER_DATE)
        );

        System.out.println();

        expectFailure(
                "Přestup do týmu " + OPEN_TEAM_ID  + ", kde hráč " + OPEN_TEAM_PLAYER_ID + " už působí.",
                () -> acquisitionDAO.transferPlayer(OPEN_TEAM_PLAYER_ID, OPEN_TEAM_ID, TRANSFER_DATE)
        );

        header("PERSON TRANSFER");

        Integer createdContractId = null;
        try {
            System.out.println("Úspěšný přestup volného hráče " + FREE_AGENT_ID
                    + " do týmu " + OPEN_TEAM_ID + " ke dni " + TRANSFER_DATE + ".");

            acquisitionDAO.transferPlayer(FREE_AGENT_ID, OPEN_TEAM_ID, TRANSFER_DATE);

            List<AcquisitionHistoryDTO> after = acquisitionDAO.findHistoryByPerson(FREE_AGENT_ID);
            printHistory(after);

            createdContractId = after.stream()
                    .filter(row -> row.acquisitionEndDate() == null && row.teamId() == OPEN_TEAM_ID)
                    .map(AcquisitionHistoryDTO::id)
                    .findFirst()
                    .orElse(null);
        } finally {
            if (createdContractId != null) {
                header("CLEANUP");

                int removed = acquisitionDAO.deleteById(createdContractId);
                System.out.println("Úklid testovací smlouvy id " + createdContractId + ", smazáno řádků: " + removed);
                System.out.println("Historie smluv hráče s id " + FREE_AGENT_ID + " po úklidu:");
                printHistory(acquisitionDAO.findHistoryByPerson(FREE_AGENT_ID));
            }
        }
    }

    private void expectFailure(String title, SqlAction action) {
        System.out.println("-- " + title);
        try {
            action.run();
            System.out.println("  CHYBA TESTU: databáze výjimku nevyhodila.");
        } catch (SQLException exception) {
            System.out.println("  Zachycena SQLException: " + exception.getMessage());
        }
    }

    private SQLException deleteQuietly(String label, SqlUpdate update, SQLException failure) {
        if (update == null) {
            return failure;
        }
        try {
            int rows = update.run();
            System.out.println("  DELETE " + label + ", řádků: " + rows);
            return failure;
        } catch (SQLException exception) {
            System.out.println("  Úklid " + label + " selhal: " + exception.getMessage());
            if (failure == null) {
                return exception;
            }
            failure.addSuppressed(exception);
            return failure;
        }
    }

    private void printPerson(Optional<PersonDetailDTO> detail) {
        detail.ifPresentOrElse(
                person -> System.out.printf(
                        "  osoba #%d %s %s (%s), game_uid=%s, email=%s, narození=%s, země=%s%n",
                        person.id(),
                        person.firstName(),
                        person.lastName(),
                        person.nickname(),
                        person.gameUid(),
                        person.email(),
                        person.birthDate(),
                        person.countryName()
                ),
                () -> System.out.println("  osoba nenalezena")
        );
    }

    private void printTeam(Optional<TeamWithManagerDTO> detail) {
        detail.ifPresentOrElse(
                team -> System.out.printf(
                        "  tým #%d %s, manažer %s %s (%s), email=%s%n",
                        team.id(),
                        team.teamName(),
                        team.managerFirstName(),
                        team.managerLastName(),
                        team.managerNickname(),
                        team.managerEmail()
                ),
                () -> System.out.println("  tým nenalezen")
        );
    }

    private void printRegistered(List<RegisteredTeamDTO> teams) {
        for (RegisteredTeamDTO team : teams) {
            System.out.printf("  tým #%d %s, registrace %s, manažer %s %s%n",
                    team.teamId(),
                    team.teamName(),
                    team.registrationDate(),
                    team.managerFirstName(),
                    team.managerLastName());
        }
    }

    private void printMatches(List<MatchDetailDTO> matches) {
        if (matches.isEmpty()) {
            System.out.println("  Turnaj nemá žádný zápas.");
            return;
        }
        for (MatchDetailDTO match : matches) {
            System.out.printf("  zápas #%d %s: %s %s - %s %s, %s%n",
                    match.id(),
                    match.phaseName(),
                    text(match.team1Name()),
                    score(match.team1Score()),
                    score(match.team2Score()),
                    text(match.team2Name()),
                    match.dateTime() == null ? "-" : DATE_TIME_FORMAT.format(match.dateTime()));
        }
    }

    private void printHistory(List<AcquisitionHistoryDTO> history) {
        if (history.isEmpty()) {
            System.out.println("  Žádná smlouva.");
            return;
        }
        for (AcquisitionHistoryDTO row : history) {
            System.out.printf("  smlouva #%d tým #%d %s, %s -> %s%n",
                    row.id(),
                    row.teamId(),
                    row.teamName(),
                    row.acquisitionDate(),
                    row.acquisitionEndDate() == null ? "aktivní" : row.acquisitionEndDate());
        }
    }

    private static String score(Integer value) {
        return value == null ? "-" : value.toString();
    }

    private static String text(String value) {
        return value == null ? "?" : value;
    }

    private static void header(String title) {
        System.out.println();
        System.out.println("\n=== " + title + " ===");
    }

    @FunctionalInterface
    private interface SqlAction {
        void run() throws SQLException;
    }

    @FunctionalInterface
    private interface SqlUpdate {
        int run() throws SQLException;
    }
}
