.class public final Lc/d/b/a/e/d/q;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/q;->g:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/q;->f:Ljava/lang/String;

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/d/q;->g:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/d/q;->f:Ljava/lang/String;

    iget-wide v2, p0, Lc/d/b/a/e/d/g$a;->c:J

    invoke-interface {v0, v1, v2, v3}, Lc/d/b/a/e/d/gc;->beginAdUnitExposure(Ljava/lang/String;J)V

    return-void
.end method
