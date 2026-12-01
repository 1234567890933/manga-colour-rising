.class public final Lc/d/b/a/e/a/qc;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static b:Lc/d/b/a/e/a/qc;


# instance fields
.field public final a:Ljava/util/concurrent/atomic/AtomicBoolean;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v0, p0, Lc/d/b/a/e/a/qc;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method
