package Utility;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Execute {
	
	final static Logger logger = LogManager.getLogger(Execute.class);

	/*
	 * Handles any exceptions thrown by the lambda and logs it
	 * Returns the lambda's return value or false if an exception occurred
	 */
	public static boolean handlingException(BooleanSupplier supplier, String errorMsgToLog) {
		try {
			return supplier.getAsBoolean();
		} catch (Exception ex) {
			logger.info("Error:  " + errorMsgToLog);
			logger.info("Exception:  " + ex);
			return false;
		}
	}	
	
	public static boolean handlingExceptionWithFinally(BooleanSupplier supplier, String errorMsgToLog, Runnable runnableFinally) {
		try {
			return supplier.getAsBoolean();
		} catch (Exception ex) {
			logger.info("Error:  " + errorMsgToLog);
			logger.info("Exception:  " + ex);
			return false;
		}
		finally {
			runnableFinally.run();
		}
	}
	
	/*
	 * Re-throw any exceptions thrown by the lambda 
	 * Returns the lambda's return value 
	 */
	public static boolean handleLogAndRethrowException(BooleanSupplier supplier, String errorMsgToLog)  {
		try {
			return supplier.getAsBoolean();
		} catch (Exception ex) {
			logger.info("Error:  " + errorMsgToLog);
			logger.info("Exception:  " + ex);
			throw ex;			
		}
	}

    /*
     * try - catch method: Return value - String
     */
    public static String handlingException(Supplier<String> supplier, String errorMsgToLog) {
        try {
            return supplier.get();
        } catch (Exception ex) {
            logger.info("Error:  " + errorMsgToLog);
            logger.info("Exception:  " + ex);
            throw ex;
        }
    }

}
