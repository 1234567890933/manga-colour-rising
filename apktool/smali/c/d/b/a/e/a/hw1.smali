.class public final Lc/d/b/a/e/a/hw1;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc/d/b/a/e/a/gw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/gw1;-><init>()V

    const-string v0, "type.googleapis.com/google.crypto.tink.AesSivKey"

    sput-object v0, Lc/d/b/a/e/a/hw1;->a:Ljava/lang/String;

    invoke-static {}, Lc/d/b/a/e/a/i12;->w()Lc/d/b/a/e/a/i12;

    invoke-static {}, Lc/d/b/a/e/a/i12;->w()Lc/d/b/a/e/a/i12;

    :try_start_0
    new-instance v0, Lc/d/b/a/e/a/gw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/gw1;-><init>()V

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lc/d/b/a/e/a/uu1;->c(Lc/d/b/a/e/a/du1;Z)V

    new-instance v0, Lc/d/b/a/e/a/jw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/jw1;-><init>()V

    invoke-static {v0}, Lc/d/b/a/e/a/uu1;->e(Lc/d/b/a/e/a/lu1;)V
    :try_end_0
    .catch Ljava/security/GeneralSecurityException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/ExceptionInInitializerError;

    invoke-direct {v1, v0}, Ljava/lang/ExceptionInInitializerError;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method
