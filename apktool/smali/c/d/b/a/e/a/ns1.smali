.class public final enum Lc/d/b/a/e/a/ns1;
.super Ljava/lang/Enum;
.source ""

# interfaces
.implements Ljava/util/concurrent/Executor;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lc/d/b/a/e/a/ns1;",
        ">;",
        "Ljava/util/concurrent/Executor;"
    }
.end annotation


# static fields
.field public static final enum b:Lc/d/b/a/e/a/ns1;

.field public static final synthetic c:[Lc/d/b/a/e/a/ns1;


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    new-instance v0, Lc/d/b/a/e/a/ns1;

    invoke-direct {v0}, Lc/d/b/a/e/a/ns1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ns1;->b:Lc/d/b/a/e/a/ns1;

    const/4 v1, 0x1

    new-array v1, v1, [Lc/d/b/a/e/a/ns1;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    sput-object v1, Lc/d/b/a/e/a/ns1;->c:[Lc/d/b/a/e/a/ns1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    const-string v0, "INSTANCE"

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static values()[Lc/d/b/a/e/a/ns1;
    .locals 1

    sget-object v0, Lc/d/b/a/e/a/ns1;->c:[Lc/d/b/a/e/a/ns1;

    invoke-virtual {v0}, [Lc/d/b/a/e/a/ns1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lc/d/b/a/e/a/ns1;

    return-object v0
.end method


# virtual methods
.method public final execute(Ljava/lang/Runnable;)V
    .locals 0

    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "MoreExecutors.directExecutor()"

    return-object v0
.end method
