.class public final Lc/d/b/a/e/a/pw1;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Lc/d/b/a/e/a/i12;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/ow1;

    invoke-direct {v0}, Lc/d/b/a/e/a/ow1;-><init>()V

    new-instance v0, Lc/d/b/a/e/a/mw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/mw1;-><init>()V

    invoke-static {}, Lc/d/b/a/e/a/i12;->w()Lc/d/b/a/e/a/i12;

    move-result-object v0

    sput-object v0, Lc/d/b/a/e/a/pw1;->a:Lc/d/b/a/e/a/i12;

    invoke-static {}, Lc/d/b/a/e/a/i12;->w()Lc/d/b/a/e/a/i12;

    invoke-static {}, Lc/d/b/a/e/a/i12;->w()Lc/d/b/a/e/a/i12;

    :try_start_0
    invoke-static {}, Lc/d/b/a/e/a/wu1;->a()V

    new-instance v0, Lc/d/b/a/e/a/mw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/mw1;-><init>()V

    new-instance v1, Lc/d/b/a/e/a/ow1;

    invoke-direct {v1}, Lc/d/b/a/e/a/ow1;-><init>()V

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lc/d/b/a/e/a/uu1;->d(Lc/d/b/a/e/a/nu1;Lc/d/b/a/e/a/du1;Z)V

    new-instance v0, Lc/d/b/a/e/a/rw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/rw1;-><init>()V

    invoke-static {v0}, Lc/d/b/a/e/a/uu1;->e(Lc/d/b/a/e/a/lu1;)V

    new-instance v0, Lc/d/b/a/e/a/uw1;

    invoke-direct {v0}, Lc/d/b/a/e/a/uw1;-><init>()V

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
