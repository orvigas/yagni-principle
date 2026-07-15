/**
 * Order processing scenario for the YAGNI principle demonstration.
 *
 * <p>No third party has ever plugged into order processing. The {@code violation} package
 * still routes every step through an event bus and listener interface built for plugins
 * that were anticipated and never requested; the {@code solution} package performs the
 * same steps directly.
 */
package com.orvigas.yagni.extensibility;
