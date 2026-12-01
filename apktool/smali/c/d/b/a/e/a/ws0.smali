.class public final Lc/d/b/a/e/a/ws0;
.super Ljava/lang/Object;
.source ""


# static fields
.field public static final d:Lc/d/b/a/e/a/tb;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc/d/b/a/e/a/tb<",
            "Lc/d/b/a/e/a/ws0;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lc/d/b/a/e/a/at0;

.field public final b:Lorg/json/JSONObject;

.field public final c:Lc/d/b/a/e/a/ai;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/vs0;

    invoke-direct {v0}, Lc/d/b/a/e/a/vs0;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ws0;->d:Lc/d/b/a/e/a/tb;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/at0;Lorg/json/JSONObject;Lc/d/b/a/e/a/ai;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/ws0;->a:Lc/d/b/a/e/a/at0;

    iput-object p2, p0, Lc/d/b/a/e/a/ws0;->b:Lorg/json/JSONObject;

    iput-object p3, p0, Lc/d/b/a/e/a/ws0;->c:Lc/d/b/a/e/a/ai;

    return-void
.end method
