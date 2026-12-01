.class public Lb/a0/y/p/a/b;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final d:Ljava/lang/String;


# instance fields
.field public final a:Lb/a0/y/p/a/c;

.field public final b:Lb/a0/y/a;

.field public final c:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Runnable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const-string v0, "DelayedWorkTracker"

    invoke-static {v0}, Lb/a0/m;->e(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lb/a0/y/p/a/b;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lb/a0/y/p/a/c;Lb/a0/y/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb/a0/y/p/a/b;->a:Lb/a0/y/p/a/c;

    iput-object p2, p0, Lb/a0/y/p/a/b;->b:Lb/a0/y/a;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lb/a0/y/p/a/b;->c:Ljava/util/Map;

    return-void
.end method
