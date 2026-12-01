.class public final synthetic Lc/d/b/a/e/a/yo;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/ip;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ip;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/yo;->b:Lc/d/b/a/e/a/ip;

    iput-object p2, p0, Lc/d/b/a/e/a/yo;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/yo;->b:Lc/d/b/a/e/a/ip;

    iget-object v1, p0, Lc/d/b/a/e/a/yo;->c:Ljava/lang/String;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/ip;->h:Lc/d/b/a/e/a/zn;

    if-eqz v0, :cond_0

    check-cast v0, Lc/d/b/a/e/a/io;

    const/4 v2, 0x4

    new-array v2, v2, [Ljava/lang/String;

    const/4 v3, 0x0

    const-string v4, "what"

    aput-object v4, v2, v3

    const/4 v3, 0x1

    const-string v4, "ExoPlayerAdapter exception"

    aput-object v4, v2, v3

    const/4 v3, 0x2

    const-string v4, "extra"

    aput-object v4, v2, v3

    const/4 v3, 0x3

    aput-object v1, v2, v3

    const-string v1, "exception"

    .line 2
    invoke-virtual {v0, v1, v2}, Lc/d/b/a/e/a/io;->c(Ljava/lang/String;[Ljava/lang/String;)V

    :cond_0
    return-void
.end method
