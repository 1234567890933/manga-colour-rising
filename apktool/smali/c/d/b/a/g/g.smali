.class public final Lc/d/b/a/g/g;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final a:Ljava/util/concurrent/Executor;


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lc/d/b/a/e/e/a;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Lc/d/b/a/e/e/a;-><init>(Landroid/os/Looper;)V

    .line 2
    new-instance v0, Lc/d/b/a/g/s;

    invoke-direct {v0}, Lc/d/b/a/g/s;-><init>()V

    sput-object v0, Lc/d/b/a/g/g;->a:Ljava/util/concurrent/Executor;

    return-void
.end method
