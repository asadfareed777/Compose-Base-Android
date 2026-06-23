#include <jni.h>
#include <string>

/**
 * In a real production scenario, these keys should be obfuscated
 * using various techniques (like string masking or splitting) to
 * make reverse engineering more difficult.
 */
extern "C" JNIEXPORT jstring JNICALL
Java_ttce_r600_composecatchup_native_NativeLib_getNativeKey(
        JNIEnv* env,
        jobject /* this */) {
    // This is a placeholder for a real production secret key.
    std::string secretKey = "PROD_API_SECRET_KEY_PLACEHOLDER_67890";
    return env->NewStringUTF(secretKey.c_str());
}
