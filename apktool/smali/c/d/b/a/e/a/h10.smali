.class public final synthetic Lc/d/b/a/e/a/h10;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/is1;


# instance fields
.field public final a:Lc/d/b/a/e/a/l10;

.field public final b:Lc/d/b/a/e/a/us1;

.field public final c:Lc/d/b/a/e/a/ct1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/l10;Lc/d/b/a/e/a/us1;Lc/d/b/a/e/a/ct1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/h10;->a:Lc/d/b/a/e/a/l10;

    iput-object p2, p0, Lc/d/b/a/e/a/h10;->b:Lc/d/b/a/e/a/us1;

    iput-object p3, p0, Lc/d/b/a/e/a/h10;->c:Lc/d/b/a/e/a/ct1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lc/d/b/a/e/a/ct1;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/h10;->a:Lc/d/b/a/e/a/l10;

    iget-object v1, p0, Lc/d/b/a/e/a/h10;->b:Lc/d/b/a/e/a/us1;

    iget-object v2, p0, Lc/d/b/a/e/a/h10;->c:Lc/d/b/a/e/a/ct1;

    check-cast p1, Lc/d/b/a/e/a/x00;

    .line 1
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_0

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/us1;->b(Ljava/lang/Object;)V

    :cond_0
    sget-object p1, Lc/d/b/a/e/a/r4;->a:Lc/d/b/a/e/a/v3;

    invoke-virtual {p1}, Lc/d/b/a/e/a/v3;->d()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Long;

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v0, v0, Lc/d/b/a/e/a/l10;->b:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-static {v2, v3, v4, p1, v0}, Lc/d/b/a/e/a/hu0;->r(Lc/d/b/a/e/a/ct1;JLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/ScheduledExecutorService;)Lc/d/b/a/e/a/ct1;

    move-result-object p1

    return-object p1
.end method
