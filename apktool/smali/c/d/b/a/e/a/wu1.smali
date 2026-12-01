.class public final Lc/d/b/a/e/a/wu1;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:Ljava/lang/String;

.field public static final c:Lc/d/b/a/e/a/i12;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/bv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/bv1;-><init>()V

    const-string v0, "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey"

    sput-object v0, Lc/d/b/a/e/a/wu1;->a:Ljava/lang/String;

    new-instance v0, Lc/d/b/a/e/a/kv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/kv1;-><init>()V

    const-string v0, "type.googleapis.com/google.crypto.tink.AesGcmKey"

    sput-object v0, Lc/d/b/a/e/a/wu1;->b:Ljava/lang/String;

    new-instance v0, Lc/d/b/a/e/a/nv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/nv1;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/hv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/hv1;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/uv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/uv1;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/yv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/yv1;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/qv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/qv1;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/bw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/bw1;-><init>()V

    invoke-static {}, Lc/d/b/a/e/a/i12;->w()Lc/d/b/a/e/a/i12;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/wu1;->c:Lc/d/b/a/e/a/i12;

    :try_start_0
    invoke-static {}, Lc/d/b/a/e/a/wu1;->a()V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public static a()V
    .locals 2

    invoke-static {}, Lc/d/b/a/e/a/dx1;->a()V

    new-instance v0, Lc/d/b/a/e/a/bv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/bv1;-><init>()V

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    new-instance v0, Lc/d/b/a/e/a/hv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/hv1;-><init>()V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    new-instance v0, Lc/d/b/a/e/a/kv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/kv1;-><init>()V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    :try_start_0
    const-string v0, "AES/GCM-SIV/NoPadding"

    .line 1
    invoke-static {v0}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_0

    move v0, v1

    goto :goto_0

    :catch_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_0

    .line 2
    new-instance v0, Lc/d/b/a/e/a/nv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/nv1;-><init>()V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    .line 3
    :cond_0
    new-instance v0, Lc/d/b/a/e/a/qv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/qv1;-><init>()V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    new-instance v0, Lc/d/b/a/e/a/uv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/uv1;-><init>()V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    new-instance v0, Lc/d/b/a/e/a/yv1;

    invoke-direct {v0}, Lc/d/b/a/e/a/yv1;-><init>()V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    new-instance v0, Lc/d/b/a/e/a/bw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/bw1;-><init>()V

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    new-instance v0, Lc/d/b/a/e/a/yu1;

    invoke-direct {v0}, Lc/d/b/a/e/a/yu1;-><init>()V

    invoke-static {v0}, Lc/d/b/a/e/a/uu1;->e(Lc/d/b/a/e/a/lu1;)V

    return-void
.end method
