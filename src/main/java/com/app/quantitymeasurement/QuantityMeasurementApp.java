package com.app.quantitymeasurement;


import com.app.quantitymeasurement.controller.QuantityMeasurementController;
import com.app.quantitymeasurement.entity.QuantityDTO;
import com.app.quantitymeasurement.repository.IQuantityMeasurementRepository;
import com.app.quantitymeasurement.repository.QuantityMeasurementRepositoryFactory;
import com.app.quantitymeasurement.service.IQuantityMeasurementService;
import com.app.quantitymeasurement.service.QuantityMeasurementServiceImpl;
import com.app.quantitymeasurement.util.ApplicationConfig;
import java.util.logging.Level;
import java.util.logging.Logger;

// uc16: application composition and repository selection

/** Boots the configured quantity measurement application layers.
 * Demonstrates comparison, conversion, arithmetic, and persistence.
 */
public class QuantityMeasurementApp {

    private static QuantityMeasurementApp instance;
    private static final Logger LOGGER = Logger.getLogger(
            QuantityMeasurementApp.class.getName());

    private final QuantityMeasurementController controller;
    private final IQuantityMeasurementRepository repository;
    private final IQuantityMeasurementService service;

    // Initializes repository, service, and controller dependencies
    private QuantityMeasurementApp() {
        ApplicationConfig config = ApplicationConfig.load();
        this.repository = QuantityMeasurementRepositoryFactory.create(config);
        this.service = new QuantityMeasurementServiceImpl(this.repository);
        this.controller = new QuantityMeasurementController(service);
        LOGGER.info("Quantity Measurement Application initialized");
    }

    // Returns the singleton application instance
    public static QuantityMeasurementApp getInstance() {
        if (instance == null) {
            instance = new QuantityMeasurementApp();
        }
        return instance;
    }

    // Returns the controller instance
    public QuantityMeasurementController getController() {
        return controller;
    }

    // Returns the repository instance
    public IQuantityMeasurementRepository getRepository() {
        return repository;
    }

    public void deleteAllMeasurements() {
        service.deleteAllMeasurements();
        LOGGER.info("Measurement history cleared");
    }

    public void closeResources() {
        repository.releaseResources();
        LOGGER.info("Repository resources released");
    }

    // Application entry point
    public static void main(String[] args) {

        QuantityMeasurementApp app = QuantityMeasurementApp.getInstance();
        QuantityMeasurementController controller = app.getController();
        QuantityDTO quantity1 = new QuantityDTO(5.0, "FEET", "LengthUnit");
        QuantityDTO quantity2 = new QuantityDTO(10.0, "INCHES", "LengthUnit");

        try {
            LOGGER.info("Comparison: "
                    + controller.performComparison(quantity1, quantity2));
            LOGGER.info("Conversion: " + controller.performConversion(
                    quantity1, new QuantityDTO(0, "INCHES", "LengthUnit")));
            LOGGER.info("Addition: " + controller.performAddition(quantity1, quantity2));
            LOGGER.info("Subtraction: "
                    + controller.performSubtraction(quantity1, quantity2));
            LOGGER.info("Division: " + controller.performDivision(quantity1, quantity2));

            LOGGER.info("Stored measurements (" + app.service.getTotalCount() + "):");
            app.service.getAllMeasurements().forEach(measurement ->
                    LOGGER.info(measurement.toString()));
            LOGGER.info("Database pool: " + app.service.getPoolStatistics());
        } catch (RuntimeException exception) {
            LOGGER.log(Level.SEVERE, "Application operation failed", exception);
            throw exception;
        } finally {
            app.closeResources();
        }
    }
}
