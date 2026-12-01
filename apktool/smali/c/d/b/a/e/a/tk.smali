.class public final synthetic Lc/d/b/a/e/a/tk;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final a:Lc/d/b/a/e/a/yk;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/yk;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tk;->a:Lc/d/b/a/e/a/yk;

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/tk;->a:Lc/d/b/a/e/a/yk;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/mk;->a:Lc/d/b/a/e/a/wk;

    const/4 v2, 0x0

    const-string v3, "getAppInstanceId"

    invoke-virtual {v0, v3, v2, v1}, Lc/d/b/a/e/a/yk;->e(Ljava/lang/String;Ljava/lang/Object;Lc/d/b/a/e/a/wk;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method
