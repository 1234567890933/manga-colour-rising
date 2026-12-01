.class public final synthetic Lc/d/b/a/e/a/tg1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# instance fields
.field public final a:Lc/d/b/a/e/a/el1;

.field public final b:Lc/d/b/a/e/a/uu0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/el1;Lc/d/b/a/e/a/uu0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/tg1;->a:Lc/d/b/a/e/a/el1;

    iput-object p2, p0, Lc/d/b/a/e/a/tg1;->b:Lc/d/b/a/e/a/uu0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/a/tg1;->a:Lc/d/b/a/e/a/el1;

    iget-object v1, p0, Lc/d/b/a/e/a/tg1;->b:Lc/d/b/a/e/a/uu0;

    check-cast p1, Lc/d/b/a/e/a/zq;

    const-string v2, "u"

    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    move-object v6, p2

    check-cast v6, Ljava/lang/String;

    if-nez v6, :cond_0

    const-string p1, "URL missing from httpTrack GMSG."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-interface {p1}, Lc/d/b/a/e/a/zq;->x()Lc/d/b/a/e/a/wf1;

    move-result-object p2

    iget-boolean p2, p2, Lc/d/b/a/e/a/wf1;->d0:Z

    if-nez p2, :cond_1

    .line 1
    iget-object p1, v0, Lc/d/b/a/e/a/el1;->a:Ljava/util/concurrent/Executor;

    new-instance p2, Lc/d/b/a/e/a/dl1;

    invoke-direct {p2, v0, v6}, Lc/d/b/a/e/a/dl1;-><init>(Lc/d/b/a/e/a/el1;Ljava/lang/String;)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    .line 2
    :cond_1
    new-instance p2, Lc/d/b/a/e/a/xu0;

    .line 3
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->j:Lc/d/b/a/b/k/b;

    .line 4
    invoke-interface {v0}, Lc/d/b/a/b/k/b;->a()J

    move-result-wide v3

    check-cast p1, Lc/d/b/a/e/a/fs;

    invoke-interface {p1}, Lc/d/b/a/e/a/fs;->r()Lc/d/b/a/e/a/zf1;

    move-result-object p1

    iget-object v5, p1, Lc/d/b/a/e/a/zf1;->b:Ljava/lang/String;

    const/4 v7, 0x2

    move-object v2, p2

    invoke-direct/range {v2 .. v7}, Lc/d/b/a/e/a/xu0;-><init>(JLjava/lang/String;Ljava/lang/String;I)V

    .line 5
    new-instance p1, Lc/d/b/a/e/a/su0;

    invoke-direct {p1, v1, p2}, Lc/d/b/a/e/a/su0;-><init>(Lc/d/b/a/e/a/uu0;Lc/d/b/a/e/a/xu0;)V

    invoke-virtual {v1, p1}, Lc/d/b/a/e/a/uu0;->a(Lc/d/b/a/e/a/gj1;)V

    return-void
.end method
