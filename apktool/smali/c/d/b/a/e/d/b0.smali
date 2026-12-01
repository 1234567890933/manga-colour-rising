.class public final Lc/d/b/a/e/d/b0;
.super Lc/d/b/a/e/d/g$a;
.source ""


# instance fields
.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Z

.field public final synthetic j:Lc/d/b/a/e/d/g;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/d/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Z)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/d/b0;->j:Lc/d/b/a/e/d/g;

    iput-object p2, p0, Lc/d/b/a/e/d/b0;->f:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/d/b0;->g:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/d/b0;->h:Ljava/lang/Object;

    iput-boolean p5, p0, Lc/d/b/a/e/d/b0;->i:Z

    const/4 p2, 0x1

    .line 1
    invoke-direct {p0, p1, p2}, Lc/d/b/a/e/d/g$a;-><init>(Lc/d/b/a/e/d/g;Z)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 8

    iget-object v0, p0, Lc/d/b/a/e/d/b0;->j:Lc/d/b/a/e/d/g;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/d/g;->h:Lc/d/b/a/e/d/gc;

    .line 2
    iget-object v2, p0, Lc/d/b/a/e/d/b0;->f:Ljava/lang/String;

    iget-object v3, p0, Lc/d/b/a/e/d/b0;->g:Ljava/lang/String;

    iget-object v0, p0, Lc/d/b/a/e/d/b0;->h:Ljava/lang/Object;

    .line 3
    new-instance v4, Lc/d/b/a/c/b;

    invoke-direct {v4, v0}, Lc/d/b/a/c/b;-><init>(Ljava/lang/Object;)V

    .line 4
    iget-boolean v5, p0, Lc/d/b/a/e/d/b0;->i:Z

    iget-wide v6, p0, Lc/d/b/a/e/d/g$a;->b:J

    invoke-interface/range {v1 .. v7}, Lc/d/b/a/e/d/gc;->setUserProperty(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/c/a;ZJ)V

    return-void
.end method
