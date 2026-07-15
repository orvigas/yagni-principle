/**
 * User storage scenario for the YAGNI principle demonstration.
 *
 * <p>The application has never run against anything but an in-memory store. The
 * {@code violation} package still routes storage through a backend-selectable interface
 * with two other backends that were started and never finished, because nobody has ever
 * needed to switch off the in-memory one; the {@code solution} package stores users
 * directly in a map.
 */
package com.orvigas.yagni.persistence;
