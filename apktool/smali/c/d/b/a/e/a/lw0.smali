.class public final synthetic Lc/d/b/a/e/a/lw0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/v00;


# instance fields
.field public final a:Lc/d/b/a/e/a/zg1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/zg1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/lw0;->a:Lc/d/b/a/e/a/zg1;

    return-void
.end method


# virtual methods
.method public final zza()Lc/d/b/a/e/a/a1;
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/lw0;->a:Lc/d/b/a/e/a/zg1;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/zg1;->a:Lc/d/b/a/e/a/ad;

    invoke-interface {v0}, Lc/d/b/a/e/a/ad;->C()Lc/d/b/a/e/a/a1;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    new-instance v1, Lc/d/b/a/e/a/qg1;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/qg1;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method
