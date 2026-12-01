.class public final Lc/d/b/a/e/a/p92;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/w92;
.implements Lc/d/b/a/e/a/m92;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/w92;",
        "Lc/d/b/a/e/a/m92;"
    }
.end annotation


# static fields
.field public static final c:Ljava/lang/Object;


# instance fields
.field public volatile a:Lc/d/b/a/e/a/w92;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/w92<",
            "TT;>;"
        }
    .end annotation
.end field

.field public volatile b:Ljava/lang/Object;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/p92;->c:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/w92;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lc/d/b/a/e/a/w92<",
            "TT;>;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lc/d/b/a/e/a/p92;->c:Ljava/lang/Object;

    iput-object v0, p0, Lc/d/b/a/e/a/p92;->b:Ljava/lang/Object;

    iput-object p1, p0, Lc/d/b/a/e/a/p92;->a:Lc/d/b/a/e/a/w92;

    return-void
.end method

.method public static b(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/w92;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P::",
            "Lc/d/b/a/e/a/w92<",
            "TT;>;T:",
            "Ljava/lang/Object;",
            ">(TP;)",
            "Lc/d/b/a/e/a/w92<",
            "TT;>;"
        }
    .end annotation

    instance-of v0, p0, Lc/d/b/a/e/a/p92;

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, Lc/d/b/a/e/a/p92;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    return-object v0
.end method

.method public static c(Lc/d/b/a/e/a/w92;)Lc/d/b/a/e/a/m92;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<P::",
            "Lc/d/b/a/e/a/w92<",
            "TT;>;T:",
            "Ljava/lang/Object;",
            ">(TP;)",
            "Lc/d/b/a/e/a/m92<",
            "TT;>;"
        }
    .end annotation

    instance-of v0, p0, Lc/d/b/a/e/a/m92;

    if-eqz v0, :cond_0

    check-cast p0, Lc/d/b/a/e/a/m92;

    return-object p0

    :cond_0
    new-instance v0, Lc/d/b/a/e/a/p92;

    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/p92;-><init>(Lc/d/b/a/e/a/w92;)V

    return-object v0
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lc/d/b/a/e/a/p92;->b:Ljava/lang/Object;

    sget-object v1, Lc/d/b/a/e/a/p92;->c:Ljava/lang/Object;

    if-ne v0, v1, :cond_3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/p92;->b:Ljava/lang/Object;

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lc/d/b/a/e/a/p92;->a:Lc/d/b/a/e/a/w92;

    invoke-interface {v0}, Lc/d/b/a/e/a/w92;->a()Ljava/lang/Object;

    move-result-object v0

    iget-object v2, p0, Lc/d/b/a/e/a/p92;->b:Ljava/lang/Object;

    if-eq v2, v1, :cond_1

    if-ne v2, v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    add-int/lit8 v3, v3, 0x76

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    add-int/2addr v3, v4

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v3, "Scoped provider was invoked recursively returning different results: "

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " & "

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ". This is likely due to a circular dependency."

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    :goto_0
    iput-object v0, p0, Lc/d/b/a/e/a/p92;->b:Ljava/lang/Object;

    const/4 v1, 0x0

    iput-object v1, p0, Lc/d/b/a/e/a/p92;->a:Lc/d/b/a/e/a/w92;

    :cond_2
    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_3
    :goto_1
    return-object v0
.end method
