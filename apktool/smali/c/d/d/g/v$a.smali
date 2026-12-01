.class public Lc/d/d/g/v$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/d/h/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc/d/d/g/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Lc/d/d/h/c;


# direct methods
.method public constructor <init>(Ljava/util/Set;Lc/d/d/h/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/Class<",
            "*>;>;",
            "Lc/d/d/h/c;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lc/d/d/g/v$a;->a:Lc/d/d/h/c;

    return-void
.end method
