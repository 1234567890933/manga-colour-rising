.class public final Lc/d/b/a/f/b/g5;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/f/b/na;

.field public final synthetic c:Lc/d/b/a/f/b/b5;


# direct methods
.method public constructor <init>(Lc/d/b/a/f/b/b5;Lc/d/b/a/f/b/na;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/f/b/g5;->c:Lc/d/b/a/f/b/b5;

    iput-object p2, p0, Lc/d/b/a/f/b/g5;->b:Lc/d/b/a/f/b/na;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/f/b/g5;->c:Lc/d/b/a/f/b/b5;

    .line 1
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 2
    invoke-virtual {v0}, Lc/d/b/a/f/b/m9;->R()V

    iget-object v0, p0, Lc/d/b/a/f/b/g5;->b:Lc/d/b/a/f/b/na;

    iget-object v0, v0, Lc/d/b/a/f/b/na;->d:Lc/d/b/a/f/b/v9;

    invoke-virtual {v0}, Lc/d/b/a/f/b/v9;->t()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/f/b/g5;->c:Lc/d/b/a/f/b/b5;

    .line 3
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 4
    iget-object v1, p0, Lc/d/b/a/f/b/g5;->b:Lc/d/b/a/f/b/na;

    .line 5
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v1, Lc/d/b/a/f/b/na;->b:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lc/d/b/a/f/b/m9;->y(Ljava/lang/String;)Lc/d/b/a/f/b/ba;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/f/b/m9;->F(Lc/d/b/a/f/b/na;Lc/d/b/a/f/b/ba;)V

    :cond_0
    return-void

    .line 6
    :cond_1
    iget-object v0, p0, Lc/d/b/a/f/b/g5;->c:Lc/d/b/a/f/b/b5;

    .line 7
    iget-object v0, v0, Lc/d/b/a/f/b/b5;->b:Lc/d/b/a/f/b/m9;

    .line 8
    iget-object v1, p0, Lc/d/b/a/f/b/g5;->b:Lc/d/b/a/f/b/na;

    .line 9
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v1, Lc/d/b/a/f/b/na;->b:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lc/d/b/a/f/b/m9;->y(Ljava/lang/String;)Lc/d/b/a/f/b/ba;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v0, v1, v2}, Lc/d/b/a/f/b/m9;->q(Lc/d/b/a/f/b/na;Lc/d/b/a/f/b/ba;)V

    :cond_2
    return-void
.end method
