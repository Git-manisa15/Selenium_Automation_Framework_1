package MyAutomatedProject.TestComponents;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Simple retry analyzer for TestNG. Retries failed tests up to
 * 'maxTry' times. Useful for retrying flaky tests that fail due to
 * transient issues.
 */
public class Retry implements IRetryAnalyzer {

	// current retry count
	int count = 0;
	// maximum retries (1 means rerun once)
	int maxTry = 1;

	@Override
	public boolean retry(ITestResult result) {
		// If current retry count is less than maxTry, increment and retry
		if (count < maxTry) {
			count++;
			return true;
		}
		return false;
	}

}
