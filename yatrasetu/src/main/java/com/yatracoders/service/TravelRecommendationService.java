package com.yatracoders.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.yatracoders.dao.TripDao;
import com.yatracoders.model.Trip;

import java.util.List;

public class TravelRecommendationService {

    private static final int MAX_TRIPS = 10;

    private final TripDao tripDao;
    private final GeminiService geminiService;
    private final ObjectMapper mapper;

    public TravelRecommendationService() {
        this.tripDao = new TripDao();
        this.geminiService = new GeminiService();
        this.mapper = new ObjectMapper();
    }

    /**
     * Gets the latest maximum 10 published trips and
     * asks Gemini to recommend from those trips only.
     */
    public GeminiService.GeminiResponse getRecommendation(
            String travelerRequest,
            String previousInteractionId)
            throws Exception {

        if (travelerRequest == null ||
                travelerRequest.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Please tell me what type of trip you are looking for."
            );
        }

        /*
         * Get latest maximum 10 published trips.
         */
        List<Trip> trips =
                tripDao.getLatestPublishedTripsForAI();

        if (trips == null || trips.isEmpty()) {

            throw new IllegalStateException(
                    "There are currently no published trips available on YatraSetu."
            );
        }

        /*
         * Safety limit.
         */
        if (trips.size() > MAX_TRIPS) {
            trips = trips.subList(0, MAX_TRIPS);
        }

        /*
         * Convert trips into compact JSON.
         */
        ArrayNode tripArray =
                mapper.createArrayNode();

        for (Trip trip : trips) {

            ObjectNode tripJson =
                    mapper.createObjectNode();

            tripJson.put(
                    "tripId",
                    safe(trip.getTripId())
            );

            tripJson.put(
                    "tripName",
                    safe(trip.getTripName())
            );

            tripJson.put(
                    "tripType",
                    safe(trip.getTripType())
            );

            tripJson.put(
                    "location",
                    safe(trip.getLocation())
            );

            tripJson.put(
                    "tripDate",
                    safe(trip.getTripDate())
            );

            tripJson.put(
                    "duration",
                    safe(trip.getDuration())
            );

            tripJson.put(
                    "price",
                    trip.getPrice()
            );

            tripJson.put(
                    "totalSeats",
                    trip.getTotalSeats()
            );

            tripJson.put(
                    "bookedSeats",
                    trip.getBookedSeats()
            );

            tripJson.put(
                    "availableSeats",
                    Math.max(
                            0,
                            trip.getTotalSeats()
                                    - trip.getBookedSeats()
                    )
            );

            tripJson.put(
                    "difficulty",
                    safe(trip.getDifficulty())
            );

            tripJson.put(
                    "description",
                    safe(trip.getDescription())
            );

            tripJson.put(
                    "itinerary",
                    safe(trip.getItinerary())
            );

            tripJson.put(
                    "pickupPoint",
                    safe(trip.getPickupPoint())
            );

            tripJson.put(
                    "guide",
                    safe(trip.getGuide())
            );

            tripJson.put(
                    "organizerName",
                    safe(trip.getOrganizerName())
            );

            tripArray.add(tripJson);
        }

        /*
         * Create a strict instruction for Gemini.
         */
        String prompt = buildPrompt(
                travelerRequest,
                tripArray
        );

        /*
         * Send the request to Gemini.
         */
        return geminiService.sendMessage(
                prompt,
                previousInteractionId
        );
    }

    /**
     * Creates the recommendation prompt.
     */
    private String buildPrompt(
            String travelerRequest,
            ArrayNode trips) {

        return """
                YATRASETU TRIP RECOMMENDATION TASK

                Traveler request:
                %s

                IMPORTANT RULES:

                1. Recommend ONLY from the trips provided below.

                2. These are the latest published trips currently
                   available on YatraSetu.

                3. There are a maximum of 10 trips in this list.

                4. NEVER invent a trip.

                5. NEVER invent a trip ID.

                6. NEVER invent a price.

                7. NEVER invent availability.

                8. NEVER recommend a trip that is not in the supplied list.

                9. Consider the traveler's:
                   - budget
                   - destination
                   - trip type
                   - duration
                   - difficulty
                   - interests
                   - number of travelers
                   - other stated preferences

                10. If one trip is clearly the best match, explain why.

                11. If multiple trips are suitable, recommend up to 3
                    of the supplied trips.

                12. If none of the supplied trips is suitable, clearly
                    say that no suitable trip was found among the currently
                    available YatraSetu trips.

                13. Do not claim that a trip is booked.

                14. Do not claim live information that is not present
                    in the supplied trip data.

                15. Keep the response concise and suitable for a chat UI.

                AVAILABLE YATRASSETU TRIPS:

                %s
                """.formatted(
                travelerRequest.trim(),
                trips.toPrettyString()
        );
    }

    /**
     * Prevent null values from entering the Gemini prompt.
     */
    private String safe(String value) {

        return value == null ? "" : value;
    }
} 