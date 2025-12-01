import config.VideoGameConfig;
import config.VideoGameEndpoints;
import org.junit.Test;

import static io.restassured.RestAssured.given;

public class VideoGameTests extends VideoGameConfig {

//    JSON body data format - Available outside class
    String gameBodyJson = "{\n" +
            "  \"category\": \"Board\",\n" +
            "  \"name\": \"Wahome\",\n" +
            "  \"rating\": \"Legend\",\n" +
            "  \"releaseDate\": \"2025-12-04\",\n" +
            "  \"reviewScore\": 90\n" +
            "}";

//    test to fetch all games
    @Test
    public void getAllGames() {
        given()
        .when()
                .get(VideoGameEndpoints.ALL_VIDEO_GAMES)
        .then();
    }

//    test to add a new game using JSON data format
    @Test
    public void createNewGameByJSON() {

        given()
                .body(gameBodyJson)
        .when()
                .post(VideoGameEndpoints.ALL_VIDEO_GAMES)
        .then();
    }

//    test to add a new game with XML data format
    @Test
    public void createNewGameByXML() {
        String gameBodyXml = "<VideoGameRequest>\n" +
                "\t<category>FootBall</category>\n" +
                "\t<name>E-Football</name>\n" +
                "\t<rating>SuperStar</rating>\n" +
                "\t<releaseDate>2026-03-09</releaseDate>\n" +
                "\t<reviewScore>95</reviewScore>\n" +
                "</VideoGameRequest>";

        given()
                .body(gameBodyXml)
                .contentType("application/xml")
                .accept("application/xml")
        .when()
                .post(VideoGameEndpoints.ALL_VIDEO_GAMES)
        .then();
    }

//    test to update a game in the db
    @Test
    public void updateGame() {
        given()
                .body(gameBodyJson)
        .when()
                .put("videogame/3")
        .then();
    }

//    test to delete a game from db
    @Test
    public void deleteGame() {
        given()
                .accept("text/plain")
                .when()
                .delete("videogame/8")
                .then();
    }

//    test to fetch a single video game
    @Test
    public void getSingleGame() {
        given()
                .pathParam("videoGameId", 7)
        .when()
                .get(VideoGameEndpoints.SINGLE_VIDEO_GAME)
        .then();
    }
}
